package com.euflausino.monitoring.adapter.output.cpu.mapper;

import com.euflausino.monitoring.adapter.output.cpu.CpuEntityJpa;
import com.euflausino.monitoring.application.entity.CpuEntity;

import java.time.LocalDateTime;
import java.util.List;

public class CpuMapperOutput {

    public static CpuEntityJpa toJpa(CpuEntity cpu) {
        return new CpuEntityJpa(
                cpu.getId(),
                cpu.getCoreFisica(),
                cpu.getCoreLogica(),
                cpu.getCpuUsage()
        );
    }
    public static CpuEntity toEntity(CpuEntityJpa cpu) {
        return new CpuEntity(
                cpu.getId(),
                cpu.getCoreFisica(),
                cpu.getCoreLogica(),
                cpu.getCpuUsage(),
                cpu.getTimestamp()
        );
    }

    public static List<CpuEntity> toEntity(List<CpuEntityJpa> finded) {
        return finded.stream().map(CpuMapperOutput::toEntity).toList();
    }

}
