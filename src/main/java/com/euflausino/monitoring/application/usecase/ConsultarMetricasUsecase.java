package com.euflausino.monitoring.application.usecase;

import com.euflausino.monitoring.application.entity.*;
import com.euflausino.monitoring.application.ports.input.*;
import com.euflausino.monitoring.application.ports.output.*;

import java.time.LocalDateTime;
import java.util.List;

public class ConsultarMetricasUsecase implements IViewCpuMetricInput, IViewDiscoMetricsInput, IViewGpuMetricsInput, IViewOsMetricsInput, IViewRamMetricsInput, IViewRedeMetricsInput {

    private final IConsultaCpuMetricOutput consultaCpuMetricOutput;
    private final IConsultarDiscoOutput consultarDiscoMetricOutput;
    private final IConsultarGpuOutput consultarGpuMetricOutput;
    private final IConsultarOsMetricsOutput consultarOsMetricOutput;
    private final IConsultarRamMetricsOutput consultarRamMetricOutput;
    private final IConsultarRedeMetricsOutput consultarRedeMetricOutput;

    public ConsultarMetricasUsecase(
            IConsultaCpuMetricOutput consultaCpuMetricOutput,
            IConsultarDiscoOutput consultarDiscoMetricOutput,
            IConsultarGpuOutput consultarGpuMetricOutput,
            IConsultarOsMetricsOutput consultarOsMetricOutput,
            IConsultarRamMetricsOutput consultarRamMetricOutput,
            IConsultarRedeMetricsOutput consultarRedeMetricOutput
    ) {
        this.consultaCpuMetricOutput = consultaCpuMetricOutput;
        this.consultarDiscoMetricOutput = consultarDiscoMetricOutput;
        this.consultarGpuMetricOutput = consultarGpuMetricOutput;
        this.consultarOsMetricOutput = consultarOsMetricOutput;
        this.consultarRamMetricOutput = consultarRamMetricOutput;
        this.consultarRedeMetricOutput = consultarRedeMetricOutput;
    }

    @Override
    public CpuEntity cpuMetrics(){
        return consultaCpuMetricOutput.findLatest();
    }

    @Override
    public List<CpuEntity> findCpuByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        return consultaCpuMetricOutput.findByTimestamp(inicio, fim);
    }

    @Override
    public DiscoEntity discoMetrics(){
        return consultarDiscoMetricOutput.findLatest();
    }

    @Override
    public List<DiscoEntity> findDiscoByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        return consultarDiscoMetricOutput.findByTimestamp(inicio, fim);
    }

    @Override
    public GpuEntity gpuMetrics(){
        return consultarGpuMetricOutput.findLatest();
    }

    @Override
    public List<GpuEntity> findGpuByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        return consultarGpuMetricOutput.findByTimestamp(inicio, fim);
    }

    @Override
    public OSEntity osMetrics(){
        return consultarOsMetricOutput.findLatest();
    }

    @Override
    public List<OSEntity> findOSByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        return consultarOsMetricOutput.findByTimestamp(inicio, fim);
    }

    @Override
    public RamEntity ramMetrics(){
        return consultarRamMetricOutput.findLatest();
    }

    @Override
    public List<RamEntity> findRamByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        return consultarRamMetricOutput.findByTimestamp(inicio, fim);
    }

    @Override
    public RedeEntity redeMetrics(){
        return consultarRedeMetricOutput.findLatest();
    }

    @Override
    public List<RedeEntity> findRedeByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        return consultarRedeMetricOutput.findByTimestamp(inicio, fim);
    }


}
