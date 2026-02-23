package com.euflausino.monitoring.adapter.output.rede;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface RedeRepository extends JpaRepository<RedeEntityJpa, String> {
    Optional<RedeEntityJpa> findTopByOrderByTimestampDesc();
    List<RedeEntityJpa> findByTimestampGreaterThanEqualAndTimestampLessThanEqual(LocalDateTime from, LocalDateTime to);
}
