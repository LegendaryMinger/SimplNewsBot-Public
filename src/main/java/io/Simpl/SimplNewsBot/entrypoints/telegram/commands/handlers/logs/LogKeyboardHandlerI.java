package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.logs;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.models.User;
import io.Simpl.SimplNewsBot.services.UserService;
import io.Simpl.SimplNewsBot.utils.KeyboardUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Обработчик команды /log. Отвечает за переход к разделу новостей
 */
@Component
@RequiredArgsConstructor
public class LogKeyboardHandlerI extends AbstractICommandHandler {

    private final UserService userService;

    private final String LOG_SECTION_MESSAGE = "⭐ Раздел новостей!";

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/log";

    }

    /**
     * Обработать команду
     */
    @Override
    public void handle(Long chatId, String messageText, Update update) {

        try {

            String username = update.getMessage().getFrom().getUserName();

            User user = userService.getUserByUsername(username);

            if (user == null) {

                IMessageSender.sendMessage(chatId, "⛔ Ошибка доступа. Пожалуйста, перезапустите бота!");
                return;

            }

            IMessageSender.sendMessage(chatId, LOG_SECTION_MESSAGE, KeyboardUtils.getLogMenuKeyboard(user.isLogSubscribed()));

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при перехода к разделу новостей");

        }

    }

}
