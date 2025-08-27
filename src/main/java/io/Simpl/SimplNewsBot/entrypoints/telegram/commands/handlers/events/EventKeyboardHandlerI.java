package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.events;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.models.User;
import io.Simpl.SimplNewsBot.services.UserService;
import io.Simpl.SimplNewsBot.utils.KeyboardUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Обработчик команды /event. Отвечает за переход к разделу событий
 */
@Component
@RequiredArgsConstructor
public class EventKeyboardHandlerI extends AbstractICommandHandler {

    private final UserService userService;

    private final String EVENT_SECTION_MESSAGE = "⭐ Раздел событий!";

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/event";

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

            IMessageSender.sendMessage(chatId, EVENT_SECTION_MESSAGE, KeyboardUtils.getEventMenuKeyboard(user.isEventSubscribed()));

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при перехода к разделу событий");

        }

    }

}
