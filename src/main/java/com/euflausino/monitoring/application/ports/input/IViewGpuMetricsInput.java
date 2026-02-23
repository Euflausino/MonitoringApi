package com.euflausino.monitoring.application.ports.input;

import com.euflausino.monitoring.application.entity.GpuEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IViewGpuMetricsInput {
    GpuEntity gpuMetrics();
    List<GpuEntity> findGpuByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
