package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.CpuEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IConsultaCpuMetricOutput {
    CpuEntity findLatest();
    List<CpuEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
