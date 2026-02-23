package com.euflausino.monitoring.adapter.output.gpu.mapper;

import com.euflausino.monitoring.adapter.output.gpu.GpuEntityJpa;
import com.euflausino.monitoring.application.entity.GpuEntity;

import java.util.List;

public class GpuMapperOutput {

    public static GpuEntity toEntity(GpuEntityJpa gpuJpa) {
        return new GpuEntity(
                gpuJpa.getId(),
                gpuJpa.getGpuName(),
                gpuJpa.getVramSize(),
                gpuJpa.getTimestamp()
        );
    }

    public static GpuEntityJpa toJpa(GpuEntity gpuEntity) {
        return new GpuEntityJpa(
                null,
                gpuEntity.getGpuName(),
                gpuEntity.getVramSize()
        );
    }

    public static List<GpuEntity> toEntity(List<GpuEntityJpa> entities) {
        return entities.stream().map(GpuMapperOutput::toEntity).toList();
    }

}
