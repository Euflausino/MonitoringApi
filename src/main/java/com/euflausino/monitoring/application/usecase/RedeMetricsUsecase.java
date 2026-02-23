package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.RedeEntity;
import com.euflausino.monitoring.application.ports.output.ISaveRedeMetricsOutput;
import oshi.SystemInfo;
import oshi.hardware.NetworkIF;

public class RedeMetricsUsecase {

    private final SystemInfo systemInfo;
    private final ISaveRedeMetricsOutput saveRedeEntity;

    public RedeMetricsUsecase(SystemInfo systemInfo, ISaveRedeMetricsOutput saveRedeEntity) {
        this.systemInfo = systemInfo;
        this.saveRedeEntity = saveRedeEntity;
    }

    public void Collect(){
        String redeName = null;
        String ip = null;
        Long upload = null;
        Long download = null;
        for (NetworkIF net : systemInfo.getHardware().getNetworkIFs()) {

            net.updateAttributes();

            redeName = net.getName();
            ip = net.getMacaddr();

            upload = net.getBytesSent();
            download = + net.getBytesRecv();
        }
         saveRedeEntity.save(new RedeEntity(
                null,
                redeName,
                ip,
                upload,
                download,
                null
        ));
    }

}
