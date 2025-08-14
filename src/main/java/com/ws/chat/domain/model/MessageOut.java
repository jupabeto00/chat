package com.ws.chat.domain.model;

import lombok.Builder;

import java.time.OffsetDateTime;

@Builder
public record MessageOut(
		String from,
		String to,
		String message,
		OffsetDateTime date
) {
}
