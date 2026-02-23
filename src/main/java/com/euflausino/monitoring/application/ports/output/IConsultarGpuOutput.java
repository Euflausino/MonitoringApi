package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.GpuEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IConsultarGpuOutput {
    GpuEntity findLatest();
    List<GpuEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
