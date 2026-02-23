package com.euflausino.monitoring.adapter.input.dto.cpu.mapper;

import com.euflausino.monitoring.adapter.input.dto.cpu.CpuInputDTO;
import com.euflausino.monitoring.application.entity.CpuEntity;

import java.util.List;

public class CpuInputMapper {

    public static CpuInputDTO toCpuDto (CpuEntity cpuEntity) {
        return new CpuInputDTO(
                cpuEntity.getId(),
                cpuEntity.getCoreFisica(),
                cpuEntity.getCoreLogica(),
                cpuEntity.getCpuUsage(),
                cpuEntity.getTimestamp()
        );
    }

    public static List<CpuInputDTO> toCpuDto (List<CpuEntity> cpuEntities) {
        return cpuEntities.stream().map(CpuInputMapper::toCpuDto).toList();
    }

}
