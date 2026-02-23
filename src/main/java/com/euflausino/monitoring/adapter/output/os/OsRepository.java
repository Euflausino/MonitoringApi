package com.euflausino.monitoring.adapter.output.os;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface OsRepository extends JpaRepository<OsEntityJpa, String> {
    Optional<OsEntityJpa> findTopByOrderByTimestampDesc();
    List<OsEntityJpa> findByTimestampGreaterThanEqualAndTimestampLessThanEqual(LocalDateTime from, LocalDateTime to);
}
