package com.qulron.qulron_yms_backend.repository;

import com.qulron.qulron_yms_backend.entity.LoadDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoadDetailRepo extends JpaRepository<LoadDetail, Long> {
    List<LoadDetail> findByLoadId (String loadId);
}
