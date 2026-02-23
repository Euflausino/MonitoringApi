package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.OSEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IConsultarOsMetricsOutput {
    OSEntity findLatest();
    List<OSEntity>findByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
