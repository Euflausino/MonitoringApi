package com.euflausino.monitoring.application.usecase;

import org.springframework.boot.CommandLineRunner;

public class MetricSchedulerUsecase {

    private final CPUMetricsUsecase cpuMetricsUsecase;
    private final DiscoMetricsUsecase discoMetricsUsecase;
    private final GPUMetricsUsecase gpuMetricsUsecase;
    private final OSMetricsUsecase osMetricsUsecase;
    private final RAMMetricsUsecase ramMetricsUsecase;
    private final RedeMetricsUsecase redeMetricsUsecase;

    public MetricSchedulerUsecase(
            CPUMetricsUsecase cpuMetricsUsecase,
            DiscoMetricsUsecase discoMetricsUsecase,
            GPUMetricsUsecase gpuMetricsUsecase,
            OSMetricsUsecase osMetricsUsecase,
            RAMMetricsUsecase ramMetricsUsecase,
            RedeMetricsUsecase redeMetricsUsecase
    ) {
        this.cpuMetricsUsecase = cpuMetricsUsecase;
        this.discoMetricsUsecase = discoMetricsUsecase;
        this.gpuMetricsUsecase = gpuMetricsUsecase;
        this.osMetricsUsecase = osMetricsUsecase;
        this.ramMetricsUsecase = ramMetricsUsecase;
        this.redeMetricsUsecase = redeMetricsUsecase;
    }

    public void collectMetrics() {
        cpuMetricsUsecase.Collect();
        discoMetricsUsecase.Collect();
        gpuMetricsUsecase.Collect();
        osMetricsUsecase.Collect();
        ramMetricsUsecase.Collect();
        redeMetricsUsecase.Collect();
    }

}
