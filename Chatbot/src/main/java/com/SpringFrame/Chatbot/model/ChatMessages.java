package com.SpringFrame.Chatbot.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="chatMessage")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChatMessages {
public ChatMessages(String chatId,
        String chatTitle,String userMessage, String botReply, LocalDateTime time) {
	super();
	this.chatId=chatId;
	this.chatTitle=chatTitle;
	this.userMessage=userMessage;
	this.botReply=botReply;
	this.time=time;
}
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	 private String chatId;
	 private String chatTitle;
	private String userMessage;
	@Column(length=2000)
	private String botReply;
	private LocalDateTime time;
}
