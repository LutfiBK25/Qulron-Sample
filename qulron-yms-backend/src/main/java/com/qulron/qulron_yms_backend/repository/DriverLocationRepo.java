package com.qulron.qulron_yms_backend.repository;

import com.qulron.qulron_yms_backend.entity.DriverLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DriverLocationRepo extends JpaRepository<DriverLocation, Long> {
}