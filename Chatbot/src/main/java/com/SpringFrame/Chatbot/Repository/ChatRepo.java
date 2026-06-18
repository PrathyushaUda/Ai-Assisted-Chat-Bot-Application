package com.SpringFrame.Chatbot.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.SpringFrame.Chatbot.model.ChatMessages;

public interface ChatRepo extends JpaRepository<ChatMessages, Integer> {
	 List<ChatMessages> findByChatIdOrderByTimeAsc(String chatId);

	    // Load chats for sidebar
	    List<ChatMessages> findAllByOrderByTimeDesc();
}
