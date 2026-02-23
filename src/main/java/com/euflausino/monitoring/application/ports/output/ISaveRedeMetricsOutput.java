package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.RedeEntity;

public interface ISaveRedeMetricsOutput {

    void save(RedeEntity redeEntity);

}
