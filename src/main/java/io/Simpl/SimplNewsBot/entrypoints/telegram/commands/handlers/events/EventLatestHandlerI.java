package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.handlers.events;

import io.Simpl.SimplNewsBot.abstracts.AbstractICommandHandler;
import io.Simpl.SimplNewsBot.models.Event;
import io.Simpl.SimplNewsBot.services.EventService;
import io.Simpl.SimplNewsBot.services.UserService;
import io.Simpl.SimplNewsBot.utils.TextUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

/**
 * Обработчик команды /event/latest. Отвечает за получение событий по команде
 */
@Component
@RequiredArgsConstructor
public class EventLatestHandlerI extends AbstractICommandHandler {

    private final EventService eventService;

    private final UserService userService;

    /**
     * Привязать команду
     */
    public String getCommand() {

        return "/event/latest";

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

            List<Event> events = eventService.getBitrixEvent(username);
            IMessageSender.sendMessage(chatId, "⭐ События на следующие 7 дней:");

            for (Event messageEvent : events) {

                StringBuilder stringBuilder = new StringBuilder();

                stringBuilder
                        .append(TextUtils.getDividerString('⎯', 5))
                        .append("\n\n");

                stringBuilder
                        .append("📌 <b>Тема события:</b> ")
                        .append(messageEvent.getName().trim())
                        .append("\n\n");

                stringBuilder
                        .append("📆 <b>Дата начала:</b> ")
                        .append(messageEvent.getDateFrom())
                        .append("\n\n");

                stringBuilder
                        .append("📆 <b>Дата окончания:</b> ")
                        .append(messageEvent.getDateTo())
                        .append("\n\n");

                stringBuilder
                        .append(TextUtils.getDividerString('⎯', 5));

                IMessageSender.sendMessage(chatId, stringBuilder.toString());

            }

        } catch (IOException | ParseException exception) {

            throw new RuntimeException("Ошибка при получении событий");

        }

    }

}
