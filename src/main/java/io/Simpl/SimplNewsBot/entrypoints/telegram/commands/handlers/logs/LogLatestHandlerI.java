package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.logs;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.models.Log;
import io.Simpl.SimplNewsBot.services.LogService;
import io.Simpl.SimplNewsBot.services.UserService;
import io.Simpl.SimplNewsBot.utils.TextUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

/**
 * Обработчик команды /log/latest. Отвечает за получение новостей по команде
 */
@Component
@RequiredArgsConstructor
public class LogLatestHandlerI extends AbstractICommandHandler {

    private final LogService logService;

    private final UserService userService;

    /**
     * Привязать команду
     */
    @Override
    public String getCommand() {

        return "/log/latest";

    }

    /**
     * Обработать команду
     */
    @Override
    public void handle(Long chatId, String messageText, Update update) {

        try {

            String username = update.getMessage().getFrom().getUserName();

            if (userService.getUserByUsername(username) == null) {

                IMessageSender.sendMessage(chatId, "⛔ Ошибка доступа. Пожалуйста, перезапустите бота!");
                return;

            }

            List<Log> logs = logService.getBitrixLog((long)5, null);
            IMessageSender.sendMessage(chatId, "⭐ Последние 5 новостей с портала:");

            for (Log messageLog : logs) {

                StringBuilder stringBuilder = new StringBuilder();

                stringBuilder
                        .append(TextUtils.getDividerString('⎯', 5))
                        .append("\n\n");

                stringBuilder
                        .append("📌 <b>Содержание:</b>")
                        .append("\n\n");

                stringBuilder
                        .append(TextUtils.getItalicContentString(messageLog.getDetailText()))
                        .append("\n\n");

                stringBuilder
                        .append("📆 <b>Дата публикации:</b> ")
                        .append(messageLog.getDatePublish())
                        .append("\n\n");

                stringBuilder
                        .append(TextUtils.getDividerString('⎯', 5));

                IMessageSender.sendMessage(chatId, stringBuilder.toString());

            }

        } catch (IOException | ParseException exception) {

            throw new RuntimeException("Ошибка при получении новостей");

        }

    }

}
