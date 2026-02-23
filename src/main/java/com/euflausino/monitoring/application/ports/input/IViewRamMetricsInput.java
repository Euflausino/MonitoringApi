package com.euflausino.monitoring.application.ports.input;

import com.euflausino.monitoring.application.entity.RamEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IViewRamMetricsInput {
    RamEntity ramMetrics();
    List<RamEntity> findRamByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
