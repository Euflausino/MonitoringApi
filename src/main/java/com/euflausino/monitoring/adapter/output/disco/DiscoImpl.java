package com.euflausino.monitoring.adapter.output.disco;

import com.euflausino.monitoring.adapter.output.disco.mapper.DiscoMapperOutput;
import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.application.entity.DiscoEntity;
import com.euflausino.monitoring.application.ports.output.IConsultarDiscoOutput;
import com.euflausino.monitoring.application.ports.output.ISaveDiscoMetricOutput;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class DiscoImpl implements ISaveDiscoMetricOutput, IConsultarDiscoOutput {

    private final DiscoRepository discoRepository;

    public DiscoImpl(DiscoRepository discoRepository) {
        this.discoRepository = discoRepository;
    }

    @Override
    public void save(DiscoEntity discoEntity) {
        discoRepository.save(DiscoMapperOutput.toJpa(discoEntity));
    }

    @Override
    public DiscoEntity findLatest() {
        DiscoEntityJpa entityJpa = discoRepository.findTopByOrderByTimestampDesc()
                .orElseThrow(() -> new MetricaNaoEncontradaException("Metrica de disco não encontrada."));
        return DiscoMapperOutput.toEntity(entityJpa);
    }

    @Override
    public List<DiscoEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        List<DiscoEntityJpa> finded = discoRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
        return DiscoMapperOutput.toEntity(finded);
    }
}
