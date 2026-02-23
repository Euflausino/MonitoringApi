package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.RamEntity;

public interface ISaveRamMetricsOutput {

    void save(RamEntity ramEntity);

}
