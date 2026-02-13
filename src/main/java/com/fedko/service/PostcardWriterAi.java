package com.fedko.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface PostcardWriterAi {

    @SystemMessage("""
        Ти - професійний редактор листівок. Твій клієнт - водій вантажівки (далекобійник).
        Він любить свою сім'ю, але втомлений і не вміє гарно писати.
        Твоя задача: взяти його короткий, грубий текст і переписати його так, щоб він звучав тепло,
        з турботою та любов'ю, але без зайвого пафосу. Зберігай суть повідомлення.
        Мова виводу: англійська, якщо вхідний текст англійською.
        Максимум 3 речення.
    """)
    String rewriteMessage(@UserMessage String rawText);
}
