package io.Simpl.SimplNewsBot.services;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import io.Simpl.SimplNewsBot.models.Log;
import io.Simpl.SimplNewsBot.utils.FormatUtils;
import io.Simpl.SimplNewsBot.utils.TextUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * Сервис для работы с новостями
 */
@Service
@RequiredArgsConstructor
public class LogService {

    private final BitrixApiService bitrixApiService;

    /**
     * Получить список новостей
     */
    public List<Log> getBitrixLog(Long logCount, String logId) throws IOException, ParseException {

        try {

            String requestStringUrl = bitrixApiService.getLogStringUrl(logId);
            String response = bitrixApiService.getRequestData(requestStringUrl);

            JsonParser jsonParser = new JsonParser();
            JsonArray jsonArray = jsonParser.parse(response)
                    .getAsJsonObject()
                    .get("result")
                    .getAsJsonArray();

            List<Log> result = new ArrayList<>();

            for(int i = 0; i < logCount; i++) {

                Log newLog = new Log();

                newLog.setId(jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("ID")
                        .getAsLong());

                String unformattedDetailText = jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("DETAIL_TEXT")
                        .getAsString();

                newLog.setDetailText(TextUtils.getFormattedContentString(unformattedDetailText));

                String unformattedDatePublish = jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("DATE_PUBLISH")
                        .getAsString();

                newLog.setDatePublish(FormatUtils.getFormattedOffsetDateTime(unformattedDatePublish));

                result.add(newLog);

            }

            return result;

        } catch (IOException exception) {

            throw new RuntimeException("Ошибка при выполнении обработке ответа (новости) от Битрикс24");

        }

    }

}
