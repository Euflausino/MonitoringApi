package com.euflausino.monitoring.adapter.output.ram.mapper;

import com.euflausino.monitoring.adapter.output.ram.RamEntityJpa;
import com.euflausino.monitoring.application.entity.RamEntity;

import java.util.List;

public class RamMapperOutput {

    public static RamEntity toEntity(RamEntityJpa jpa){
       return new RamEntity(
               jpa.getId(),
               jpa.getTotal(),
               jpa.getFree(),
               jpa.getSwapTotal(),
               jpa.getSwapUsed(),
               jpa.getTimestamp()
       );
    }

    public static RamEntityJpa toJpa(RamEntity ramEntity){
        return new RamEntityJpa(
                null,
                ramEntity.getTotal(),
                ramEntity.getFree(),
                ramEntity.getSwapTotal(),
                ramEntity.getSwapUsed()
        );
    }

    public static List<RamEntity> toEntity(List<RamEntityJpa> ramEntities){
        return ramEntities.stream().map(RamMapperOutput::toEntity).toList();
    }

}
