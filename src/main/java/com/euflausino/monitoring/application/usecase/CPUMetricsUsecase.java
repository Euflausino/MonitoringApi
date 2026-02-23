package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.CpuEntity;
import com.euflausino.monitoring.application.ports.output.ISaveCpuMetricOutput;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;

public class CPUMetricsUsecase {

    private final SystemInfo systemInfo;
    private final ISaveCpuMetricOutput saveCpuMetric;
    private long[] prevTicks;


    public CPUMetricsUsecase(SystemInfo systemInfo, ISaveCpuMetricOutput saveCpuMetricOutput) {
        this.systemInfo = systemInfo;
        this.saveCpuMetric = saveCpuMetricOutput;
        this.prevTicks = systemInfo.getHardware()
                .getProcessor()
                .getSystemCpuLoadTicks();;
    }

    public void Collect(){
        CentralProcessor cpu = systemInfo.getHardware().getProcessor();

        double cpuLoad =
                cpu.getSystemCpuLoadBetweenTicks(prevTicks) * 100;

        prevTicks = cpu.getSystemCpuLoadTicks();

         saveCpuMetric.save(new CpuEntity(
                null,
                cpu.getPhysicalProcessorCount(),
                cpu.getLogicalProcessorCount(),
                cpuLoad,
                null
        ));
    }
}
