package com.qulron.qulron_yms_backend.service;

import com.qulron.qulron_yms_backend.dto.BrokerLoadDTO;
import com.qulron.qulron_yms_backend.entity.*;
import com.qulron.qulron_yms_backend.enums.Status;
import com.qulron.qulron_yms_backend.repository.*;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class BrokerService {

    @Value("${app.system-user}")
    private String SYSTEM_USER;

    @Autowired
    private OpenLoadRepo openLoadRepo;

    @Autowired
    private OpenLoadDetailRepo openLoadDetailRepo;

    @Autowired
    private OpenOrderRepo openOrderRepo;

    @Autowired
    private LoadMasterRepo loadMasterRepo;

    @Autowired
    private LoadDetailRepo loadDetailRepo;

    @Autowired
    private OrderRepo orderRepo;

    // Submit An Order
    @Transactional
    public BrokerLoadDTO submitLoad(BrokerLoadDTO submitReq) {

        BrokerLoadDTO response = new BrokerLoadDTO();

        // Basic Validation
        if (submitReq == null) {
            response.setStatusCode(400);
            response.setMessage("Request cannot be null");
            return response;
        }

        if (submitReq.getOrderNumber() == null || submitReq.getOrderNumber().trim().isEmpty()) {
            response.setStatusCode(400);
            response.setMessage("Order number is required");
            return response;
        }

        if (submitReq.getBrokerName() == null || submitReq.getBrokerName().trim().isEmpty()) {
            response.setStatusCode(400);
            response.setMessage("Broker name is required");
            return response;
        }

        if (submitReq.getDriverName() == null || submitReq.getDriverName().trim().isEmpty()) {
            response.setStatusCode(400);
            response.setMessage("Driver name is required");
            return response;
        }

        if (submitReq.getPhoneNumber() == null || submitReq.getPhoneNumber().trim().isEmpty()) {
            response.setStatusCode(400);
            response.setMessage("Phone number is required");
            return response;
        }

        try {
            // Check if order already in the YMS system
            Optional<OpenLoadDetail> validateOpenOrder = openLoadDetailRepo
                    .findByOrderNumber(submitReq.getOrderNumber());
            if (validateOpenOrder.isEmpty()) {
                response.setStatusCode(400);
                response.setMessage("Order doesn't exist, If you think this is wrong please contact us");
                response.setMessageCode("Message_Code_2");
                log.info("Order: {} does not exist",submitReq.getOrderNumber());
                return response;
            }

            OpenLoadDetail foundOrder = validateOpenOrder.get();
            if (foundOrder.getOrderStatus() != Status.CREATED) {
                response.setStatusCode(400);
                response.setMessage("Order had been already assigned, If you think this is wrong please contact us");
                response.setMessageCode("Message_Code_3");
                log.info("Order: {} had been already assigned",submitReq.getOrderNumber());
                return response;
            }

            // Check if phone number already has an order attached to it
            Optional<LoadMaster> existingLoadForPhone = loadMasterRepo.findByPhoneNumberAndLoadStatusIn(
                    submitReq.getPhoneNumber(),
                    List.of(Status.CREATED, Status.ACTIVATED, Status.STARTED));

            if (existingLoadForPhone.isPresent()) {
                response.setStatusCode(400);
                response.setMessage(
                        "This phone number already has an active order. Please use a different phone number or contact us if you think this is wrong");
                response.setMessageCode("Message_Code_4");
                log.info("This phone number: {} already has an active order.",submitReq.getPhoneNumber());
                return response;
            }

            String orderLoadId = foundOrder.getLoadId();

            // Check if order is in WMS with correct broker name
            Optional<OpenLoad> openLoad = openLoadRepo.findByLoadIdAndBrokerName(
                    orderLoadId,
                    submitReq.getBrokerName().toLowerCase());
            if (openLoad.isEmpty()) {
                response.setStatusCode(400);
                response.setMessage(
                        "Order number or broker name is incorrect. Please verify both fields and try again. If you think this is wrong please contact us");
                response.setMessageCode("Message_Code_5");
                return response;
            }

            OpenLoad foundOpenLoad = openLoad.get();

            LoadMaster loadMaster = new LoadMaster();
            loadMaster.setLoadId(foundOpenLoad.getLoadId());
            loadMaster.setLoadStatus(Status.CREATED);
            loadMaster.setBrokerName(foundOpenLoad.getBrokerName());
            loadMaster.setDriverName(submitReq.getDriverName());
            loadMaster.setPhoneNumber(submitReq.getPhoneNumber());
            loadMaster.setAppointmentDateTime(foundOpenLoad.getAppointmentDateTime());
            loadMaster.setPotentialWeight(foundOpenLoad.getPotentialWeight());
            loadMaster.setRecordCreateId(SYSTEM_USER);
            loadMaster.setRecordCreateDate(LocalDateTime.now());

            LoadMaster loadResult = loadMasterRepo.save(loadMaster);

            if (loadResult.getId() > 0) {
                String orderNumbers = "";
                List<OpenLoadDetail> openLoadDetailList = openLoadDetailRepo.findByLoadId(loadResult.getLoadId());
                // Go through each and add save LoadDetail Class and Save Order Class
                for (OpenLoadDetail openLoadDetail : openLoadDetailList) {
                    try {
                        // Create LoadDetail entry
                        LoadDetail loadDetail = new LoadDetail();
                        loadDetail.setLoadId(openLoadDetail.getLoadId());
                        loadDetail.setOrderNumber(openLoadDetail.getOrderNumber());
                        loadDetail.setOrderStatus(Status.CREATED);
                        loadDetail.setIsMarriedLoad(openLoadDetail.getIsMarriedLoad());

                        LoadDetail savedLoadDetail = loadDetailRepo.save(loadDetail);

                        if (savedLoadDetail.getId() > 0) {
                            Optional<OpenOrder> openOrder = openOrderRepo
                                    .findByOrderNumber(savedLoadDetail.getOrderNumber());
                            if (openOrder.isPresent()) {
                                OpenOrder foundOpenOrder = openOrder.get();
                                // Create Order entry
                                Order order = new Order();
                                order.setOrderNumber(foundOpenOrder.getOrderNumber());
                                order.setOrderStatus(Status.CREATED);
                                order.setWarehouse(foundOpenOrder.getWarehouse());
                                order.setWarehouse_code(foundOpenOrder.getWarehouse_code());
                                order.setWarehouseAddress(foundOpenOrder.getWarehouseAddress());
                                order.setCustomerName(foundOpenOrder.getCustomerName());
                                order.setCustomerAddress(foundOpenOrder.getCustomerAddress());
                                order.setRecordCreateId(SYSTEM_USER);
                                order.setRecordCreateDate(LocalDateTime.now());
                                Order savedOrder = orderRepo.save(order);
                                if (savedOrder.getId() <= 0) {
                                    log.error("Failed to save order for order number: {}",
                                            openLoadDetail.getOrderNumber());
                                    throw new RuntimeException("Failed to save order");
                                }
                                orderNumbers = savedOrder.getOrderNumber() + " ";

                                foundOpenOrder.setOrderStatus(Status.ACTIVATED);
                                openOrderRepo.save(foundOpenOrder);
                            } else {
                                log.error("Failed to save order for order number: {} , it was not found",
                                        openLoadDetail.getOrderNumber());
                                throw new RuntimeException("Failed to save order, order was not found");
                            }

                            // Update OpenLoadDetail status to ACTIVATED
                            openLoadDetail.setOrderStatus(Status.ACTIVATED);
                            openLoadDetailRepo.save(openLoadDetail);



                        } else {
                            log.error("Failed to save load detail for order number: {}",
                                    openLoadDetail.getOrderNumber());
                            throw new RuntimeException("Failed to save load detail");
                        }

                    } catch (Exception e) {
                        log.error("Error processing open load detail for order number: {}",
                                openLoadDetail.getOrderNumber(), e);
                        throw new RuntimeException("Failed to process load detail: " + e.getMessage());
                    }

                }

                foundOpenLoad.setLoadStatus(Status.ACTIVATED);
                openLoadRepo.save(foundOpenLoad);

                // Set success response
                response.setStatusCode(200);
                response.setMessage("Order submitted successfully, Driver can now login using their phone number upon arriving to the facility");
                response.setMessageCode("Message_Code_1");
                log.info("Load: {} with Order Numbers: {} was submitted successfully", loadResult.getLoadId(), orderNumbers);

            } else {
                response.setStatusCode(500);
                response.setMessage("Failed to save load");
            }

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setError("Internal Server Error " + e.getMessage());
            return response;
        }

        return response;
    }
}
