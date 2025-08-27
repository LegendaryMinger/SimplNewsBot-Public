package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.others;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.utils.KeyboardUtils;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Обработчик команды /back. Отвечает за переход к предыдущему разделу
 */
@Component
public class BackHandlerI extends AbstractICommandHandler {

    private final String BACK_TO_MAIN_SECTION_MESSAGE = "⭐ Главное меню!";

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/back";

    }

    /**
     * Обработать команду
     */
    @Override
    public void handle(Long chatId, String messageText, Update update) {

        try {

            IMessageSender.sendMessage(chatId, BACK_TO_MAIN_SECTION_MESSAGE, KeyboardUtils.getMainMenuKeyboard());

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при переходе к предыдущему разделу меню");

        }

    }

}
