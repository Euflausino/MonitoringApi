package com.euflausino.monitoring.adapter.output.rede.mapper;

import com.euflausino.monitoring.adapter.output.rede.RedeEntityJpa;
import com.euflausino.monitoring.application.entity.RedeEntity;

import java.util.List;

public class RedeMapperOutput {

    public static RedeEntity toEntity(RedeEntityJpa jpa) {
        return new RedeEntity(
                jpa.getId(),
                jpa.getInterfaceRede(),
                jpa.getIp(),
                jpa.getUpload(),
                jpa.getDownload(),
                jpa.getTimestamp()
        );
    }

    public static RedeEntityJpa toJpa(RedeEntity entity) {
        return new RedeEntityJpa(
                null,
                entity.getInterfaceRede(),
                entity.getIp(),
                entity.getUpload(),
                entity.getDownload()
        );
    }

    public static List<RedeEntity> toEntity(List<RedeEntityJpa> jpa) {
        return jpa.stream().map(RedeMapperOutput::toEntity).toList();
    }

}
