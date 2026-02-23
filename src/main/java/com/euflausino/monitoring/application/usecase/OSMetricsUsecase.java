package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.OSEntity;
import com.euflausino.monitoring.application.ports.output.ISaveOsMetricOutput;
import oshi.SystemInfo;
import oshi.software.os.OperatingSystem;

public class OSMetricsUsecase {

    private final SystemInfo systemInfo;
    private final ISaveOsMetricOutput saveOsMetric;

    public OSMetricsUsecase(SystemInfo systemInfo, ISaveOsMetricOutput saveOsMetric) {
        this.systemInfo = systemInfo;
        this.saveOsMetric = saveOsMetric;
    }

    public void Collect(){
        OperatingSystem os = systemInfo.getOperatingSystem();

         saveOsMetric.save(new OSEntity(
                null,
                os.toString(),
                null
        ));
    }

}
