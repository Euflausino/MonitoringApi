package com.euflausino.monitoring.config;

import com.euflausino.monitoring.application.ports.output.*;
import com.euflausino.monitoring.application.usecase.*;
import com.euflausino.monitoring.application.usecase.MetricSchedulerUsecase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import oshi.SystemInfo;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Configuration
public class BeanConfig {

    @Bean
    ConsultarMetricasUsecase consultarMetricasUsecase(
            IConsultaCpuMetricOutput consultaCpuMetricOutput,
            IConsultarDiscoOutput consultarDiscoMetricOutput,
            IConsultarGpuOutput consultarGpuMetricOutput,
            IConsultarOsMetricsOutput consultarOsMetricOutput,
            IConsultarRamMetricsOutput consultarRamMetricOutput,
            IConsultarRedeMetricsOutput consultarRedeMetricOutput
    ) {
        return new ConsultarMetricasUsecase(
                consultaCpuMetricOutput,
                consultarDiscoMetricOutput,
                consultarGpuMetricOutput,
                consultarOsMetricOutput,
                consultarRamMetricOutput,
                consultarRedeMetricOutput
        );
    }
    
    @Bean
    CPUMetricsUsecase cpuMetricsUsecase(SystemInfo systemInfo, ISaveCpuMetricOutput saveCpuMetric){
        return new CPUMetricsUsecase(systemInfo, saveCpuMetric);
    }
    
    @Bean
    DiscoMetricsUsecase discoMetricsUsecase(SystemInfo systemInfo, ISaveDiscoMetricOutput saveDiscoMetric){
        return new DiscoMetricsUsecase(systemInfo, saveDiscoMetric);
    }
    
    @Bean
    GPUMetricsUsecase gpuMetricsUsecase(SystemInfo systemInfo, ISaveGpuMetricOutput saveGpuMetric){
        return new GPUMetricsUsecase(systemInfo, saveGpuMetric);
    }
    
    @Bean
    OSMetricsUsecase osMetricsUsecase(SystemInfo systemInfo, ISaveOsMetricOutput saveOsMetric){
        return new OSMetricsUsecase(systemInfo, saveOsMetric);
    }
    
    @Bean
    RAMMetricsUsecase ramMetricsUsecase(SystemInfo systemInfo, ISaveRamMetricsOutput saveRamMetrics){
        return new RAMMetricsUsecase(systemInfo, saveRamMetrics);
    }

    @Bean
    RedeMetricsUsecase redeMetricsUsecase(SystemInfo systemInfo, ISaveRedeMetricsOutput saveRedeMetrics){
        return new RedeMetricsUsecase(systemInfo, saveRedeMetrics);
    }

    @Bean
    SystemInfo systemInfo() {
        return new SystemInfo();
    }

    @Bean
    MetricSchedulerUsecase metricsScheduler(
            CPUMetricsUsecase cpuMetricsUsecase,
            DiscoMetricsUsecase discoMetricsUsecase,
            GPUMetricsUsecase gpuMetricsUsecase,
            OSMetricsUsecase osMetricsUsecase,
            RAMMetricsUsecase ramMetricsUsecase,
            RedeMetricsUsecase redeMetricsUsecase
    ) {
        return new MetricSchedulerUsecase(
                cpuMetricsUsecase,
                discoMetricsUsecase,
                gpuMetricsUsecase,
                osMetricsUsecase,
                ramMetricsUsecase,
                redeMetricsUsecase);
    }

    @Bean
    public ScheduledExecutorService scheduledExecutorService(
            MetricSchedulerUsecase scheduler
    ) {
        ScheduledExecutorService executor =
                Executors.newSingleThreadScheduledExecutor();

        executor.scheduleAtFixedRate(
                scheduler::collectMetrics,
                0,
                2,
                TimeUnit.MINUTES
        );
        return executor;
    }

}
