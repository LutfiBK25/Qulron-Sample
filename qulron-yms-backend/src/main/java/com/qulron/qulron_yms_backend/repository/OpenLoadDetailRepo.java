package com.qulron.qulron_yms_backend.repository;

import com.qulron.qulron_yms_backend.entity.OpenLoadDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OpenLoadDetailRepo extends JpaRepository<OpenLoadDetail, Long> {
    Optional<OpenLoadDetail> findByOrderNumber (String orderNumber);
    List<OpenLoadDetail> findByLoadId (String loadId);
}
