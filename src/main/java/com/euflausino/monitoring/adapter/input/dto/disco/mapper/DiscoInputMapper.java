package com.euflausino.monitoring.adapter.input.dto.disco.mapper;

import com.euflausino.monitoring.adapter.input.dto.disco.DiscoInputDTO;
import com.euflausino.monitoring.application.entity.DiscoEntity;

import java.util.List;

public class DiscoInputMapper {

    public static DiscoInputDTO toDiscoDTO(DiscoEntity entity){
        return new DiscoInputDTO(
                entity.getId(),
                entity.getDisco(),
                entity.getTotalSpace(),
                entity.getFreeSpace(),
                entity.getRead(),
                entity.getWrite(),
                entity.getTimestamp()
        );
    }

    public static List<DiscoInputDTO> toDiscoDto (List<DiscoEntity> entities){
        return entities.stream().map(DiscoInputMapper::toDiscoDTO).toList();
    }

}
