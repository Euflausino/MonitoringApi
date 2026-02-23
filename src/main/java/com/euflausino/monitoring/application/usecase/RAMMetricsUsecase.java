package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.RamEntity;
import com.euflausino.monitoring.application.ports.output.ISaveRamMetricsOutput;
import oshi.SystemInfo;
import oshi.hardware.GlobalMemory;

public class RAMMetricsUsecase {

    private final SystemInfo systemInfo;
    private final ISaveRamMetricsOutput saveRamMetrics;

    public RAMMetricsUsecase(SystemInfo systemInfo, ISaveRamMetricsOutput saveRamMetrics) {
        this.systemInfo = systemInfo;
        this.saveRamMetrics = saveRamMetrics;
    }

    public void Collect(){
        GlobalMemory memory = systemInfo.getHardware().getMemory();
          saveRamMetrics.save(new RamEntity(
                null,
                memory.getTotal(),
                memory.getAvailable(),
                memory.getVirtualMemory().getSwapTotal(),
                memory.getVirtualMemory().getSwapUsed(),
                null
        ));
    }
    
}
