package com.euflausino.monitoring.adapter.output.ram;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface RamRepository extends JpaRepository<RamEntityJpa, String> {
    Optional<RamEntityJpa> findTopByOrderByTimestampDesc();
    List<RamEntityJpa> findByTimestampGreaterThanEqualAndTimestampLessThanEqual(LocalDateTime from, LocalDateTime to);
}
