package com.euflausino.monitoring.adapter.output.rede;

import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.adapter.output.rede.mapper.RedeMapperOutput;
import com.euflausino.monitoring.application.entity.RedeEntity;
import com.euflausino.monitoring.application.ports.output.IConsultarRedeMetricsOutput;
import com.euflausino.monitoring.application.ports.output.ISaveRedeMetricsOutput;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class RedeImpl implements ISaveRedeMetricsOutput, IConsultarRedeMetricsOutput {

    private final RedeRepository redeRepository;

    public RedeImpl(RedeRepository redeRepository) {
        this.redeRepository = redeRepository;
    }

    @Override
    public void save(RedeEntity redeEntity) {
        redeRepository.save(RedeMapperOutput.toJpa(redeEntity));
    }

    @Override
    public RedeEntity findLatest() {
        RedeEntityJpa entityJpa = redeRepository.findTopByOrderByTimestampDesc()
                .orElseThrow(() -> new MetricaNaoEncontradaException("Metrica de rede não encontrada."));
        return RedeMapperOutput.toEntity(entityJpa);
    }

    @Override
    public List<RedeEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        List<RedeEntityJpa> jpa =  redeRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
        return RedeMapperOutput.toEntity(jpa);
    }
}
