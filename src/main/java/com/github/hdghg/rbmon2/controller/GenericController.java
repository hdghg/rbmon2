package com.github.hdghg.rbmon2.controller;

import com.github.hdghg.rbmon2.service.TelegramService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenericController {

    @Autowired
    private TelegramService telegramService;

    @GetMapping("/version-message")
    public void testMessage() {
        String disMsg = """
                Версия 0.4.0
                """;
        telegramService.sendMessage(disMsg);
    }
}
