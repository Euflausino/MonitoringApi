package com.euflausino.monitoring.application.ports.input;

import com.euflausino.monitoring.application.entity.RedeEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IViewRedeMetricsInput {
    RedeEntity redeMetrics();
    List<RedeEntity> findRedeByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
