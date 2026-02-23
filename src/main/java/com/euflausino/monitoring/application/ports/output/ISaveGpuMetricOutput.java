package com.euflausino.monitoring.application.ports.output;

import com.euflausino.monitoring.application.entity.GpuEntity;

public interface ISaveGpuMetricOutput {

    void save(GpuEntity gpuEntity);

}
