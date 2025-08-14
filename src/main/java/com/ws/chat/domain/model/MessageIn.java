package com.ws.chat.domain.model;

import java.time.OffsetDateTime;

public record MessageIn(
		String from,
		String to,
		String message,
		OffsetDateTime date
) {
}
