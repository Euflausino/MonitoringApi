package com.euflausino.monitoring.adapter.output.os.mapper;

import com.euflausino.monitoring.adapter.output.os.OsEntityJpa;
import com.euflausino.monitoring.application.entity.OSEntity;

import java.util.List;

public class OsMapperOutput {

    public static OSEntity toEntity(OsEntityJpa osEntityJpa) {
        return new OSEntity(
                osEntityJpa.getId(),
                osEntityJpa.getSystem(),
                osEntityJpa.getTimestamp()
        );
    }

    public static OsEntityJpa toJpa(OSEntity osEntity) {
        return new OsEntityJpa(
                osEntity.getId(),
                osEntity.getSystem()
        );
    }

    public static List<OSEntity> toEntity(List<OsEntityJpa> osEntities) {
        return osEntities.stream().map(OsMapperOutput::toEntity).toList();
    }

}
