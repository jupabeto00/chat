package com.ws.chat.infrastructure.driving.rest;

import com.ws.chat.application.port.ChatService;
import com.ws.chat.domain.model.MessageOut;
import com.ws.chat.infrastructure.driving.mapper.MessageMapper;
import com.ws.chat.infrastructure.driving.model.MessageTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
public class WSController {

	private ChatService chatService;
	private MessageMapper messageMapper;

	@Autowired
	public void setChatService(ChatService chatService) {
		this.chatService = chatService;
	}

	@Autowired
	public void setMessageMapper(MessageMapper messageMapper) {
		this.messageMapper = messageMapper;
	}

	@MessageMapping("/chat")
	public MessageOut send(MessageTemplate message) {
		return chatService.send(messageMapper.toDomain(message));
	}
}
