package com.ws.chat.application.port;

import com.ws.chat.domain.model.MessageIn;
import com.ws.chat.domain.model.MessageOut;

public interface ChatService {

	MessageOut send(MessageIn messageIn);
}
