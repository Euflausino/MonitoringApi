package com.euflausino.monitoring.adapter.input.dto.os;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record OsInputDTO(
         String id,
         String system,
         LocalDateTime timestamp
) {
}
