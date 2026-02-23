package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.RamEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IConsultarRamMetricsOutput {
    RamEntity findLatest();
    List<RamEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
