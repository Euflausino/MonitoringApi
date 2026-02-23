package com.euflausino.monitoring.adapter.output.gpu;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface GpuRepository extends JpaRepository<GpuEntityJpa, String> {
    Optional<GpuEntityJpa> findTopByOrderByTimestampDesc();
    List<GpuEntityJpa> findByTimestampGreaterThanEqualAndTimestampLessThanEqual(LocalDateTime from, LocalDateTime to);
}
