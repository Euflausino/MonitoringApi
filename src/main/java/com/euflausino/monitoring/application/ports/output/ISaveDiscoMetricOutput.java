package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.DiscoEntity;

public interface ISaveDiscoMetricOutput {

    void save(DiscoEntity discoEntity);

}
