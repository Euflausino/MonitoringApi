package com.euflausino.monitoring.adapter.output.cpu;

import com.euflausino.monitoring.adapter.output.cpu.mapper.CpuMapperOutput;
import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.application.entity.CpuEntity;
import com.euflausino.monitoring.application.ports.output.IConsultaCpuMetricOutput;
import com.euflausino.monitoring.application.ports.output.ISaveCpuMetricOutput;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class CpuImpl implements ISaveCpuMetricOutput, IConsultaCpuMetricOutput {

    private final CpuRepository cpuRepository;

    public CpuImpl(CpuRepository cpuRepository) {
        this.cpuRepository = cpuRepository;
    }

    @Override
    public void save(CpuEntity cpu) {
       cpuRepository.save(CpuMapperOutput.toJpa(cpu));
    }

    @Override
    public CpuEntity findLatest() {
       CpuEntityJpa finded = cpuRepository.findTopByOrderByTimestampDesc()
               .orElseThrow(() -> new MetricaNaoEncontradaException("Metrica de CPU não encontrada."));
       return CpuMapperOutput.toEntity(finded);
    }

    @Override
    public List<CpuEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        List<CpuEntityJpa> bdEntity = cpuRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
        return CpuMapperOutput.toEntity(bdEntity);
    }
}
