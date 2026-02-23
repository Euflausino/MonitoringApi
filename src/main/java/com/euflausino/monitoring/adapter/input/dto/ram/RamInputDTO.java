package com.euflausino.monitoring.adapter.input.dto.ram;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record RamInputDTO(
        String id,
        Long total,
        Long free,
        Long swapTotal,
        Long swapUsed,
        LocalDateTime timestamp
) {
}
