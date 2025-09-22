package com.qulron.qulron_yms_backend.repository;

import com.qulron.qulron_yms_backend.entity.OpenOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OpenOrderRepo extends JpaRepository<OpenOrder, Long> {
    Optional<OpenOrder> findByOrderNumber (String orderNumber);
}
