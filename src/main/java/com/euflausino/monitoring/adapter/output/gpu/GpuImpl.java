package com.euflausino.monitoring.adapter.output.gpu;

import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.adapter.output.gpu.mapper.GpuMapperOutput;
import com.euflausino.monitoring.application.entity.GpuEntity;
import com.euflausino.monitoring.application.ports.output.IConsultarGpuOutput;
import com.euflausino.monitoring.application.ports.output.ISaveGpuMetricOutput;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class GpuImpl implements ISaveGpuMetricOutput, IConsultarGpuOutput {

    private final GpuRepository gpuRepository;

    public GpuImpl(GpuRepository gpuRepository) {
        this.gpuRepository = gpuRepository;
    }

    @Override
    public void save(GpuEntity gpuEntity) {
        gpuRepository.save(GpuMapperOutput.toJpa(gpuEntity));
    }

    @Override
    public GpuEntity findLatest() {
        GpuEntityJpa entityJpa = gpuRepository.findTopByOrderByTimestampDesc()
                .orElseThrow(() -> new MetricaNaoEncontradaException("Metrica de GPU não encontrada."));
        return GpuMapperOutput.toEntity(entityJpa);
    }

    @Override
    public List<GpuEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        List<GpuEntityJpa> finded = gpuRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
        return GpuMapperOutput.toEntity(finded);
    }
}
