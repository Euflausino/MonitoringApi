package com.euflausino.monitoring.adapter.output.cpu;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface CpuRepository extends JpaRepository<CpuEntityJpa, String> {
    Optional<CpuEntityJpa> findTopByOrderByTimestampDesc();
    List<CpuEntityJpa> findByTimestampGreaterThanEqualAndTimestampLessThanEqual(LocalDateTime from, LocalDateTime to);

}
