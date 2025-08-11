package com.ws.chat.infrastructure.driving.rest;

import com.ws.chat.infrastructure.driving.model.MessageTemplate;
import com.ws.chat.infrastructure.driving.model.OutputMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
public class WSController {

	@MessageMapping("/chat")
	@SendTo("/chat/messages")
	public OutputMessage send(MessageTemplate message) {
		String time = new SimpleDateFormat("HH:mm").format(new Date());
		return new OutputMessage(message.from(), message.text(), time);
	}
}
