package io.Simpl.SimplNewsBot.services;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.Simpl.SimplNewsBot.models.Event;
import io.Simpl.SimplNewsBot.models.User;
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
 * Сервис для работы с событиями
 */
@Service
@RequiredArgsConstructor
public class EventService {

    private final BitrixApiService bitrixApiService;

    private final UserService userService;

    /**
     * Получить список событий
     */
    public List<Event> getBitrixEvent(String username) throws IOException, ParseException {

        try {

            User user = userService.getUserByUsername(username);

            String requestStringUrl = bitrixApiService.getEventStringUrl(user.getBitrixId());
            String response = bitrixApiService.getRequestData(requestStringUrl);

            JsonParser jsonParser = new JsonParser();
            JsonArray jsonArray = jsonParser.parse(response)
                    .getAsJsonObject()
                    .get("result")
                    .getAsJsonArray();

            List<Event> result = new ArrayList<>();

            for(int i = 0; i < jsonArray.size(); i++) {

                Event newEvent = new Event();

                newEvent.setId(jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("ID")
                        .getAsLong());

                String unformattedName = jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("NAME")
                        .getAsString();

                newEvent.setName(TextUtils.getFormattedContentString(unformattedName));

                String unformattedDateFrom = jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("DATE_FROM")
                        .getAsString();

                newEvent.setDateFrom(FormatUtils.getFormattedLocalDateTime(unformattedDateFrom));

                String unformattedDateTo = jsonArray
                        .get(i)
                        .getAsJsonObject()
                        .get("DATE_TO")
                        .getAsString();

                newEvent.setDateTo(FormatUtils.getFormattedLocalDateTime(unformattedDateTo));

                result.add(newEvent);

            }

            return result;

        } catch (IOException exception) {

            throw new RuntimeException("Ошибка при выполнении обработке ответа (события) от Битрикс24");

        }

    }

    /**
     * Получить событие по ID
     */
    public Event getBitrixEventById(Long eventId) {

        try {

            String requestStringUrl = bitrixApiService.getEventByIdStringUrl(eventId);
            String response = bitrixApiService.getRequestData(requestStringUrl);

            JsonParser jsonParser = new JsonParser();
            JsonObject jsonObject = jsonParser.parse(response)
                    .getAsJsonObject()
                    .get("result")
                    .getAsJsonObject();

            Event newEvent = new Event();

            newEvent.setId(jsonObject
                    .get("ID")
                    .getAsLong());

            String unformattedName = jsonObject
                    .get("NAME")
                    .getAsString();

            newEvent.setName(TextUtils.getFormattedContentString(unformattedName));

            String unformattedDateFrom = jsonObject
                    .get("DATE_FROM")
                    .getAsString();

            newEvent.setDateFrom(FormatUtils.getFormattedLocalDateTime(unformattedDateFrom));

            String unformattedDateTo = jsonObject
                    .get("DATE_TO")
                    .getAsString();

            newEvent.setDateTo(FormatUtils.getFormattedLocalDateTime(unformattedDateTo));

            return newEvent;

        } catch (IOException exception) {

            throw new RuntimeException("Ошибка при выполнении обработке ответа (события) от Битрикс24");

        }

    }

    /**
     * Получить ID владельца календаря
     */
    public Long getCalendarOwnerId(Long eventId) {

        try {

            String requestStringUrl = bitrixApiService.getEventByIdStringUrl(eventId);
            String response = bitrixApiService.getRequestData(requestStringUrl);

            JsonParser jsonParser = new JsonParser();
            JsonObject jsonObject = jsonParser.parse(response)
                    .getAsJsonObject()
                    .get("result")
                    .getAsJsonObject();

            return jsonObject.get("OWNER_ID").getAsLong();

        } catch (IOException exception) {

            throw new RuntimeException("Ошибка при выполнении обработке ответа (события) от Битрикс24");

        }

    }

}
