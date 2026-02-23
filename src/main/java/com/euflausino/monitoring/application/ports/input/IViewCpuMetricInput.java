package com.euflausino.monitoring.application.ports.input;

import com.euflausino.monitoring.application.entity.CpuEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IViewCpuMetricInput {
    CpuEntity cpuMetrics();
    List<CpuEntity> findCpuByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
