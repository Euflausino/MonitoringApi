package com.euflausino.monitoring.adapter.input.dto.rede.mapper;

import com.euflausino.monitoring.adapter.input.dto.rede.RedeInputDTO;
import com.euflausino.monitoring.application.entity.RedeEntity;

import java.util.List;

public class RedeInputMapper {

    public static RedeInputDTO toRedeDTO (RedeEntity redeEntity) {
        return new RedeInputDTO(
                redeEntity.getId(),
                redeEntity.getInterfaceRede(),
                redeEntity.getIp(),
                redeEntity.getUpload(),
                redeEntity.getDownload(),
                redeEntity.getTimestamp()
        );
    }

    public static List<RedeInputDTO> toRedeDto (List<RedeEntity> redeEntities) {
        return redeEntities.stream().map(RedeInputMapper::toRedeDTO).toList();
    }

}
