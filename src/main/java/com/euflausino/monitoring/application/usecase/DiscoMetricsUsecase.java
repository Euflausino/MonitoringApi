package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.DiscoEntity;
import com.euflausino.monitoring.application.ports.output.ISaveDiscoMetricOutput;
import oshi.SystemInfo;
import oshi.hardware.HWDiskStore;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;

public class DiscoMetricsUsecase {

    private final SystemInfo systemInfo;
    private final ISaveDiscoMetricOutput saveDiscoMetric;

    public DiscoMetricsUsecase(SystemInfo systemInfo, ISaveDiscoMetricOutput saveDiscoMetric) {
        this.systemInfo = systemInfo;
        this.saveDiscoMetric = saveDiscoMetric;
    }

    public void Collect(){
        FileSystem fs = systemInfo.getOperatingSystem().getFileSystem();

        String diskName = null;
        Long totaLSpace = null;
        Long usedSpace = null;
        Long getReads = null;
        Long getWrites = null;

        for (OSFileStore store : fs.getFileStores()) {
            diskName =  store.getName();
            totaLSpace = store.getTotalSpace();
            usedSpace = store.getUsableSpace();
        }
        for (HWDiskStore disk : systemInfo.getHardware().getDiskStores()) {
            getReads = disk.getReads();
            getWrites = disk.getWrites();
        }
         saveDiscoMetric.save(new DiscoEntity(
                null,
                diskName,
                totaLSpace,
                usedSpace,
                getReads,
                getWrites,
                null
        ));
    }
}
