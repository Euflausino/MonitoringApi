package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.OSEntity;

public interface ISaveOsMetricOutput {

    void save(OSEntity osEntity);

}
