package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.CpuEntity;

public interface ISaveCpuMetricOutput {

    void save(CpuEntity cpu);

}
