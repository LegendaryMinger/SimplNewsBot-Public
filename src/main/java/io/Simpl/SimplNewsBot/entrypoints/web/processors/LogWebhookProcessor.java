package io.Simpl.SimplNewsBot.entrypoints.web.processors;

import io.Simpl.SimplNewsBot.services.LogService;
import io.Simpl.SimplNewsBot.utils.TextUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Процессор работы с запросом о появлении новости
 */
@Service
@RequiredArgsConstructor
public class LogWebhookProcessor {

    private final LogService logService;

    /**
     * Создать сообщение о появлении новости
     */
    public String processGetLog(Map<String, String> params) {

        try {

            var logId = params.get("data[FIELDS][POST_ID]");
            var log = logService.getBitrixLog((long)1, logId).getFirst();

            StringBuilder stringBuilder = new StringBuilder();

            stringBuilder
                    .append(TextUtils.getDividerString('⎯', 5))
                    .append("\n\n");

            stringBuilder
                    .append("⭐ <b>Новость получена автоматически!</b>")
                    .append("\n\n");

            stringBuilder
                    .append("📌 <b>Содержание:</b>")
                    .append("\n\n");

            stringBuilder
                    .append(TextUtils.getItalicContentString(log.getDetailText()))
                    .append("\n\n");

            stringBuilder
                    .append("📆 <b>Дата публикации:</b> ")
                    .append(log.getDatePublish())
                    .append("\n\n");

            stringBuilder
                    .append(TextUtils.getDividerString('⎯', 5));

            return stringBuilder.toString();

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при парсинге новости");

        }

    }

}
