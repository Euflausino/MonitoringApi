package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.GpuEntity;
import com.euflausino.monitoring.application.ports.output.ISaveGpuMetricOutput;
import oshi.SystemInfo;
import oshi.hardware.GraphicsCard;

public class GPUMetricsUsecase {

    private final SystemInfo systemInfo;
    private final ISaveGpuMetricOutput saveGpuMetric;

    public GPUMetricsUsecase(SystemInfo systemInfo, ISaveGpuMetricOutput saveGpuMetric) {
        this.systemInfo = systemInfo;
        this.saveGpuMetric = saveGpuMetric;
    }

    public void Collect(){
        String gpuName = null;
        Long vram = null;
        for (GraphicsCard gpu : systemInfo.getHardware().getGraphicsCards()) {
            gpuName = gpu.getName();
            vram = gpu.getVRam();
        }
         saveGpuMetric.save(new GpuEntity(
                null,
                gpuName,
                vram,
                null
        ));
    }

}
