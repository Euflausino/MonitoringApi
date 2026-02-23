package com.euflausino.monitoring.adapter.input.dto.os.mapper;

import com.euflausino.monitoring.adapter.input.dto.os.OsInputDTO;
import com.euflausino.monitoring.application.entity.OSEntity;

import java.util.List;

public class OsInputMapper {

    public static OsInputDTO toOsDTO (OSEntity osEntity) {
        return new OsInputDTO(
                osEntity.getId(),
                osEntity.getSystem(),
                osEntity.getTimestamp()
        );
    }

    public static List<OsInputDTO> toOsDto (List<OSEntity> osEntities) {
        return osEntities.stream().map(OsInputMapper::toOsDTO).toList();
    }

}
