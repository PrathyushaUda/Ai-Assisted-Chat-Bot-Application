package com.SpringFrame.Chatbot.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.SpringFrame.Chatbot.Repository.ChatRepo;
import com.SpringFrame.Chatbot.model.Service.ChatService;

import jakarta.servlet.http.HttpSession;
@Controller
public class ChatController {
	@Autowired
	ChatRepo chatrepo;
	@Autowired
	ChatService chatservice;
	@GetMapping("/chatbot")
	public String chatbotPage(
	        @RequestParam(required = false) String chatId,
	        Model model,
	        HttpSession session) {

	    if (session.getAttribute("user") == null) {
	        return "redirect:/login";
	    }

	    if (chatId != null) {
	        session.setAttribute("chatId", chatId);
	    }

	    String currentChatId =
	            (String) session.getAttribute("chatId");

	    if (currentChatId == null) {
	        currentChatId = UUID.randomUUID().toString();
	        session.setAttribute("chatId", currentChatId);
	    }

	    model.addAttribute(
	            "chatHistory",
	            chatservice.getChatHistory(currentChatId));

	    model.addAttribute(
	            "previousChats",
	            chatservice.getAllChats());

	    return "chatbot";
	}
	

    @PostMapping("/sendMessage")
    public String sendMessage(@RequestParam String message,
                              HttpSession session) {

        String chatId = (String) session.getAttribute("chatId");

        if (chatId == null) {
            chatId = UUID.randomUUID().toString();
            session.setAttribute("chatId", chatId);
        }

        chatservice.chat(chatId, message);

        return "redirect:/chatbot";
    }

    @GetMapping("/newChat")
    public String newChat(HttpSession session) {

        session.setAttribute(
                "chatId",
                UUID.randomUUID().toString());

        return "redirect:/chatbot";
    }

    @GetMapping("/clearHistory")
    public String clearHistory(HttpSession session) {

        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }

        chatrepo.deleteAll();

        return "redirect:/chatbot";
    }
}