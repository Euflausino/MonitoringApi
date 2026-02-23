package com.euflausino.monitoring.adapter.output.disco;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface DiscoRepository extends JpaRepository<DiscoEntityJpa, String> {
    Optional<DiscoEntityJpa> findTopByOrderByTimestampDesc();
    List<DiscoEntityJpa> findByTimestampGreaterThanEqualAndTimestampLessThanEqual(LocalDateTime from, LocalDateTime to);

}
