package com.ws.chat.infrastructure.driving.model;

import java.time.OffsetDateTime;

public record MessageTemplate(
		String from,
		String to,
		String message,
		OffsetDateTime date
) {
}
