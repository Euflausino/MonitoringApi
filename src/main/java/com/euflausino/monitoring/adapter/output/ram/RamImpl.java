package com.euflausino.monitoring.adapter.output.ram;

import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.adapter.output.ram.mapper.RamMapperOutput;
import com.euflausino.monitoring.application.entity.RamEntity;
import com.euflausino.monitoring.application.ports.output.IConsultarRamMetricsOutput;
import com.euflausino.monitoring.application.ports.output.ISaveRamMetricsOutput;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class RamImpl implements ISaveRamMetricsOutput, IConsultarRamMetricsOutput {

    private final RamRepository ramRepository;

    public RamImpl(RamRepository ramRepository) {
        this.ramRepository = ramRepository;
    }

    @Override
    public void save(RamEntity ramEntity) {
        ramRepository.save(RamMapperOutput.toJpa(ramEntity));
    }

    @Override
    public RamEntity findLatest() {
        RamEntityJpa entityJpa = ramRepository.findTopByOrderByTimestampDesc()
                .orElseThrow(() -> new MetricaNaoEncontradaException("Metrica de memoria Ram não encontrada."));
        return RamMapperOutput.toEntity(entityJpa);
    }

    @Override
    public List<RamEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        List<RamEntityJpa> jpa = ramRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
        return RamMapperOutput.toEntity(jpa);
    }
}
