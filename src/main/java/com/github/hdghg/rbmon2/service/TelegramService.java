package com.github.hdghg.rbmon2.service;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TelegramService {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.chat.id}")
    private Long chatId;


    public void sendMessage(String messageText) {
        TelegramBot bot = new TelegramBot(botToken);
        bot.execute(new SendMessage((Long) chatId, messageText));
    }
}
