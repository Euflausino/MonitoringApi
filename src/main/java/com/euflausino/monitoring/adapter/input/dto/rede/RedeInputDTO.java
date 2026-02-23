package com.euflausino.monitoring.adapter.input.dto.rede;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record RedeInputDTO(
        String id,
        String interfaceRede,
        String ip,
        Long upload,
        Long download,
        LocalDateTime timestamp
) {
}
