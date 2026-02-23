package com.euflausino.monitoring.application.ports.input;

import com.euflausino.monitoring.application.entity.OSEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IViewOsMetricsInput {
    OSEntity osMetrics();
    List<OSEntity> findOSByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
