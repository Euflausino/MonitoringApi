package com.euflausino.monitoring.adapter.input.dto.gpu.mapper;

import com.euflausino.monitoring.adapter.input.dto.gpu.GpuInputDTO;
import com.euflausino.monitoring.application.entity.GpuEntity;

import java.util.List;

public class GpuInputMapper {

    public static GpuInputDTO toGpuDTO(GpuEntity gpuEntity) {
        return new GpuInputDTO(
                gpuEntity.getId(),
                gpuEntity.getGpuName(),
                gpuEntity.getVramSize(),
                gpuEntity.getTimestamp()
        );
    }

    public static List<GpuInputDTO> toGpuDto (List<GpuEntity> entities) {
        return entities.stream().map(GpuInputMapper::toGpuDTO).toList();
    }

}
