package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.events;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.models.User;
import io.Simpl.SimplNewsBot.services.UserService;
import io.Simpl.SimplNewsBot.utils.KeyboardUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Обработчик команды /event/subscribe. Отвечает за смену статуса подписки на автоматическое получение событий
 */
@Component
@RequiredArgsConstructor
public class EventSubscribeHandlerI extends AbstractICommandHandler {

    private final UserService userService;

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/event/subscribe";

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

            messageText = user.isEventSubscribed() ? "❌ Вы отписались от получения событий!" : "✔ Вы подписались на получение событий!";

            user.setEventSubscribed(!user.isEventSubscribed());
            userService.saveUser(user);

            IMessageSender.sendMessage(chatId, messageText, KeyboardUtils.getEventMenuKeyboard(user.isEventSubscribed()));

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при смене статуса подписки на получение событий");

        }

    }

}
