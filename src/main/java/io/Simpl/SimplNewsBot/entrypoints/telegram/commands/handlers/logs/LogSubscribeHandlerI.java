package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.logs;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.models.User;
import io.Simpl.SimplNewsBot.services.UserService;
import io.Simpl.SimplNewsBot.utils.KeyboardUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.io.IOException;
import java.text.ParseException;

/**
 *
 * Обработчик команды /log/subscribe. Отвечает за смену статуса подписки на автоматическое получение новостей
 *
 */

@Component
@RequiredArgsConstructor
public class LogSubscribeHandlerI extends AbstractICommandHandler {

    private final UserService userService;

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/log/subscribe";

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

            messageText = user.isLogSubscribed() ? "❌ Вы отписались от получения новостей!" : "✔ Вы подписались на получение новостей!";

            user.setLogSubscribed(!user.isLogSubscribed());
            userService.saveUser(user);

            IMessageSender.sendMessage(chatId, messageText, KeyboardUtils.getLogMenuKeyboard(user.isLogSubscribed()));

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при смене статуса подписки на получение новостей");

        }

    }

}
