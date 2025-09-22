package com.qulron.qulron_yms_backend.repository;

import com.qulron.qulron_yms_backend.entity.OpenLoad;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OpenLoadRepo extends JpaRepository<OpenLoad, Long> {
    Optional<OpenLoad> findByLoadIdAndBrokerName (String loadId, String brokerName);
}
