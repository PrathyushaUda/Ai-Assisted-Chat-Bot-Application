package com.SpringFrame.Chatbot.model.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.SpringFrame.Chatbot.Repository.ChatRepo;
import com.SpringFrame.Chatbot.model.ChatMessages;
import com.SpringFrame.Chatbot.model.OllamaRequest;
import com.SpringFrame.Chatbot.model.OllamaResponse;

@Service
public class ChatService {

	@Autowired
	private RestTemplate restTemplate;

	@Autowired
	ChatRepo chatrepo;

	private final String OLLAMA_URL = "http://localhost:11434/api/generate";

	private final String PRIMARY_MODEL = "phi3:mini";
	private final String FALLBACK_MODEL = "tinyllama";

	public String chat(String chatId, String message) {

	    String replyMessage;

	    try {
	        replyMessage = callOllama(PRIMARY_MODEL, message);
	    } catch (Exception e) {
	        System.out.println("Primary model failed, switching to fallback...");
	        replyMessage = callOllama(FALLBACK_MODEL, message);
	    }

	    String chatTitle = message;

	    ChatMessages chat = new ChatMessages();

	    chat.setChatId(chatId);
	    chat.setChatTitle(chatTitle);
	    chat.setUserMessage(message);
	    chat.setBotReply(replyMessage);
	    chat.setTime(LocalDateTime.now());

	    chatrepo.save(chat);

	    return replyMessage;
	}
	public List<ChatMessages> getChatHistory(String chatId) {
		return chatrepo.findByChatIdOrderByTimeAsc(chatId);
	}

	public List<ChatMessages> getAllChats() {
		return chatrepo.findAllByOrderByTimeDesc();
	}

	private String callOllama(String model, String message) {

		OllamaRequest request = new OllamaRequest(model, message, false);

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		HttpEntity<OllamaRequest> entity = new HttpEntity<>(request, headers);

		ResponseEntity<OllamaResponse> response = restTemplate.postForEntity(OLLAMA_URL, entity, OllamaResponse.class);

		return response.getBody().getResponse();
	}
}