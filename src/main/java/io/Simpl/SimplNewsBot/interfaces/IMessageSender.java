package io.Simpl.SimplNewsBot.interfaces;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;

/**
 * Общий интерфейс для модуля отправки сообщений
 */
public interface IMessageSender {

    /**
     * Отправить сообщение (без клавиатуры)
     */
    void sendMessage(Long chatId, String messageText);

    /**
     * Отправить сообщение (с клавиатурой)
     */
    void sendMessage(Long chatId, String messageText, ReplyKeyboard replyKeyboard);

    /**
     * Удалить сообщение
     */
    void deleteMessage(Long chatId, Integer messageId);

}
