package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.others;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.services.StartService;
import io.Simpl.SimplNewsBot.utils.KeyboardUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboard;

import java.io.IOException;

/**
 * Обработчик команды /start. Отвечает за запуск бота и валидацию пользователя
 */
@Component
@RequiredArgsConstructor
public class StartHandlerI extends AbstractICommandHandler {

    private final StartService startService;

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/start";

    }

    /**
     * Обработать команду
     */
    @Override
    public void handle(Long chatId, String messageText, Update update) {

        try {

            String username = update.getMessage().getFrom().getUserName();

            messageText = startService.verifyUser(chatId, username) ? startService.getWelcomeMessage() : startService.getVerifyErrorMessage();
            ReplyKeyboard replyKeyboard = KeyboardUtils.getMainMenuKeyboard();

            IMessageSender.sendMessage(chatId, messageText, replyKeyboard);

        } catch (IOException exception) {

            throw new RuntimeException("Ошибка при валидации пользователя");

        }

    }

}
