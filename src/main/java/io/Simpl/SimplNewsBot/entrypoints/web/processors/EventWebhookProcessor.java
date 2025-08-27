package io.Simpl.SimplNewsBot.entrypoints.web.processors;

import io.Simpl.SimplNewsBot.services.EventService;
import io.Simpl.SimplNewsBot.utils.TextUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Процессор работы с запросом о появлении события
 */
@Service
@RequiredArgsConstructor
public class EventWebhookProcessor {

    private final EventService eventService;

    /**
     * Создать сообщение о появлении события
     */
    public String processGetEvent(Map<String, String> params) {

        try {

            var eventId = Long.valueOf(params.get("data[id]"));
            var event = eventService.getBitrixEventById(eventId);

            StringBuilder stringBuilder = new StringBuilder();

            stringBuilder
                    .append(TextUtils.getDividerString('⎯', 5))
                    .append("\n\n");

            stringBuilder
                    .append("⭐ <b>Событие получено автоматически!</b>")
                    .append("\n\n");

            stringBuilder
                    .append("📌 <b>Тема события:</b> ")
                    .append(event.getName().trim())
                    .append("\n\n");

            stringBuilder
                    .append("📆 <b>Дата начала:</b> ")
                    .append(event.getDateFrom())
                    .append("\n\n");

            stringBuilder
                    .append("📆 <b>Дата окончания:</b> ")
                    .append(event.getDateTo())
                    .append("\n\n");

            stringBuilder
                    .append(TextUtils.getDividerString('⎯', 5));

            return stringBuilder.toString();

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при парсинге события");

        }

    }

    public long getCalendarOwnerId(Map<String, String> params) {
        try {

            var eventId = Long.valueOf(params.get("data[id]"));

            return eventService.getCalendarOwnerId(eventId);

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при парсинге новости");

        }
    }

}
