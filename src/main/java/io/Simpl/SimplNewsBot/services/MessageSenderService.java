package io.Simpl.SimplNewsBot.services;

import io.Simpl.SimplNewsBot.entrypoints.telegram.TelegramBot;
import io.Simpl.SimplNewsBot.interfaces.IMessageSender;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

/**
 * Сервис для отправки сообщений в Telegram-чат
 */
@Service
@RequiredArgsConstructor
public class MessageSenderService implements IMessageSender {

    private final Integer MESSAGE_MAX_LENGTH = 4096;

    private final TelegramBot telegramBot;

    /**
     * Отправить сообщение (без клавиатуры)
     */
    @Override
    public void sendMessage(Long chatId, String messageText) {

        sendMessage(chatId, messageText, null);

    }

    /**
     * Отправить сообщение (с клавиатурой)
     */
    @Override
    public void sendMessage(Long chatId, String messageText, ReplyKeyboard replyKeyboard) {

        try {

            if (messageText == null) {

                confirmSendMessage(chatId, "", replyKeyboard);
                return;

            }

            String[] messageParagraphs = messageText.split("(?<=\\n\\n)");
            StringBuilder stringBuilder = new StringBuilder();

            for (String messageParagraph : messageParagraphs) {

                if (stringBuilder.length() + messageParagraph.length() > MESSAGE_MAX_LENGTH) {

                    confirmSendMessage(chatId, stringBuilder.toString().trim(), replyKeyboard);

                    replyKeyboard = null;
                    stringBuilder.setLength(0);

                }

                stringBuilder.append(messageParagraph);

            }

            if (!stringBuilder.isEmpty()) {

                confirmSendMessage(chatId, stringBuilder.toString().trim(), replyKeyboard);

            }

        } catch (Exception exception) {

            throw new RuntimeException("Не удалось отправить сообщение");

        }

    }

    /**
     * Удалить сообщение
     */
    @Override
    public void deleteMessage(Long chatId, Integer messageId) {

        DeleteMessage deleteMessage = new DeleteMessage();

        deleteMessage.setChatId(chatId);
        deleteMessage.setMessageId(messageId);

        try {

            telegramBot.execute(deleteMessage);

        } catch (TelegramApiException exception) {

            throw new RuntimeException("Ошибка при удалении новости");

        }

    }

    /**
     * Подтвердить отправку сообщения
     */
    private void confirmSendMessage(Long chatId, String messageText, ReplyKeyboard replyKeyboard) {

        SendMessage sendMessage = new SendMessage();

        sendMessage.setChatId(chatId.toString());
        sendMessage.setText(messageText);
        sendMessage.setReplyMarkup(replyKeyboard);
        sendMessage.setParseMode("HTML");

        try {

            telegramBot.execute(sendMessage);

        } catch (TelegramApiException exception) {

            throw new RuntimeException("Не удалось отправить сообщение");

        }

    }

}
