package com.euflausino.monitoring.application.ports.input;

import com.euflausino.monitoring.application.entity.DiscoEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IViewDiscoMetricsInput {
    DiscoEntity discoMetrics();
    List<DiscoEntity> findDiscoByTimestamp(LocalDateTime inicio, LocalDateTime fim);
}
