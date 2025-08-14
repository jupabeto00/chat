package com.ws.chat.application.impl;

import com.ws.chat.application.port.ChatService;
import com.ws.chat.domain.model.MessageIn;
import com.ws.chat.domain.model.MessageOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService {

	private SimpMessagingTemplate template;

	@Autowired
	public void setTemplate(SimpMessagingTemplate template) {
		this.template = template;
	}

	@SendTo("/chat/messages")

	@Override
	public MessageOut send(MessageIn messageIn) {
		template.convertAndSend("/chat/messages", messageIn);
		return MessageOut.builder()
				.from(messageIn.from())
				.to(messageIn.to())
				.message(messageIn.message())
				.date(messageIn.date())
				.build();
	}
}
