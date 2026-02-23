package com.euflausino.monitoring.adapter.input.dto.disco;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record DiscoInputDTO(
        String id,
        String disco,
        Long totalSpace,
        Long freeSpace,
        Long read,
        Long write,
        LocalDateTime timestamp
) {
}
