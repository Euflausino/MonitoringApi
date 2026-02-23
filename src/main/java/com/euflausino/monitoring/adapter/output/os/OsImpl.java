package com.euflausino.monitoring.adapter.output.os;

import com.euflausino.monitoring.adapter.output.exceptions.MetricaNaoEncontradaException;
import com.euflausino.monitoring.adapter.output.os.mapper.OsMapperOutput;
import com.euflausino.monitoring.application.entity.OSEntity;
import com.euflausino.monitoring.application.ports.output.IConsultarOsMetricsOutput;
import com.euflausino.monitoring.application.ports.output.ISaveOsMetricOutput;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class OsImpl implements ISaveOsMetricOutput, IConsultarOsMetricsOutput {

    private final OsRepository osRepository;

    public OsImpl(OsRepository osRepository) {
        this.osRepository = osRepository;
    }

    @Override
    public void save(OSEntity osEntity) {
        osRepository.save(OsMapperOutput.toJpa(osEntity));
    }

    @Override
    public OSEntity findLatest() {
        OsEntityJpa entityJpa = osRepository.findTopByOrderByTimestampDesc()
                .orElseThrow(() -> new MetricaNaoEncontradaException("Metrica de Systema não encontrada."));
        return OsMapperOutput.toEntity(entityJpa);
    }

    @Override
    public List<OSEntity> findByTimestamp(LocalDateTime inicio, LocalDateTime fim) {
        List<OsEntityJpa>jpa = osRepository.findByTimestampGreaterThanEqualAndTimestampLessThanEqual(inicio, fim);
        return OsMapperOutput.toEntity(jpa);
    }
}
