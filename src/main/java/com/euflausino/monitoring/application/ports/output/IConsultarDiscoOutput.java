package com.euflausino.monitoring.application.ports.output;


import com.euflausino.monitoring.application.entity.DiscoEntity;

import java.time.LocalDateTime;
import java.util.List;

public interface IConsultarDiscoOutput {
    DiscoEntity findLatest();
    List<DiscoEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim);

}
