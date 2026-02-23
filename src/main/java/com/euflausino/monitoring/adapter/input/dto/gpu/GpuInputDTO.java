package com.euflausino.monitoring.adapter.input.dto.gpu;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record GpuInputDTO(
         String id,
         String gpuName,
         Long vramSize,
         LocalDateTime timestamp
) {
}
