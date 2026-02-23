package com.euflausino.monitoring.adapter.input.dto.ram.mapper;

import com.euflausino.monitoring.adapter.input.dto.ram.RamInputDTO;
import com.euflausino.monitoring.application.entity.RamEntity;

import java.util.List;

public class RamInputMapper {

    public static RamInputDTO toRamDTO (RamEntity entity) {
        return new RamInputDTO(
                entity.getId(),
                entity.getTotal(),
                entity.getFree(),
                entity.getSwapTotal(),
                entity.getSwapUsed(),
                entity.getTimestamp()
        );
    }

    public static List<RamInputDTO> toRamDto (List<RamEntity> entities) {
        return entities.stream().map(RamInputMapper::toRamDTO).toList();
    }

}
