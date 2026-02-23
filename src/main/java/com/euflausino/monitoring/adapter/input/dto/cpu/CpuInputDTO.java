package com.euflausino.monitoring.adapter.input.dto.cpu;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record CpuInputDTO(
         String id,
         Integer coreFisica,
         Integer coreLogica,
         Double cpuUsage,
         LocalDateTime timestamp
) {
}
