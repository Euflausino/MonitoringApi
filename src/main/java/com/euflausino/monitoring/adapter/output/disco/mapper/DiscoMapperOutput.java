package com.euflausino.monitoring.adapter.output.disco.mapper;

import com.euflausino.monitoring.adapter.output.disco.DiscoEntityJpa;
import com.euflausino.monitoring.application.entity.DiscoEntity;

import java.util.List;

public class DiscoMapperOutput {

    public static DiscoEntity toEntity(DiscoEntityJpa jpa){
        return new DiscoEntity(
                jpa.getId(),
                jpa.getDisco(),
                jpa.getTotalSpace(),
                jpa.getFreeSpace(),
                jpa.getRead(),
                jpa.getWrite(),
                jpa.getTimestamp()
        );
    }

    public static DiscoEntityJpa toJpa(DiscoEntity entity){
        return new DiscoEntityJpa(
                null,
                entity.getDisco(),
                entity.getTotalSpace(),
                entity.getFreeSpace(),
                entity.getRead(),
                entity.getWrite()
        );
    }

    public static List<DiscoEntity> toEntity(List<DiscoEntityJpa> entities){
        return entities.stream().map(DiscoMapperOutput::toEntity).toList();
    }

}
