package com.sesmos.hff.dto.record;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record AlertRecord(
        String id,
        String message,
        String type,
        LocalDateTime timestamp
) {}