package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.RedeEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IConsultarRedeMetricsOutput {
    RedeEntity findLatest();
    List<RedeEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
