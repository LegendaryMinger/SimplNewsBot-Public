package io.Simpl.SimplNewsBot.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Сервис для отправки запросов к Битрикс24
 */
@Service
public class BitrixApiService {

    @Value("${bitrix.api.domain}")
    private String domain;


    @Value("${bitrix.api.token.user.search}")
    private String userSearchToken;

    @Value("${bitrix.api.token.log}")
    private String logToken;

    @Value("${bitrix.api.token.event}")
    private String eventToken;

    @Value("${bitrix.api.token.eventById}")
    private String eventByIdToken;

    /**
     * Создать URL для получения списка пользователей
     */
    public String getUserStringUrl(String userName) {

        return String.format("%s/rest/502/%s/user.search.json?UF_USR_1653466765684=@%s", domain, userSearchToken, userName);

    }

    /**
     * Создать URL для получения новостей
     */
    public String getLogStringUrl(String logId) {

        if (logId == null) {

            return String.format("%s/rest/502/%s/log.blogpost.get.json", domain, logToken);

        } else {

            return String.format("%s/rest/502/%s/log.blogpost.get.json?POST_ID=%s", domain, logToken, logId);

        }

    }

    /**
     * Создать URL для получения списка событий
     */
    public String getEventStringUrl(Long bitrixId) {

        String dateFrom = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        String dateTo = LocalDate.now().plusDays(7).format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        return String.format("%s/rest/502/%s/calendar.event.get.json?type=user&ownerId=%s&from=%s&to=%s", domain, eventToken, bitrixId, dateFrom, dateTo);

    }

    /**
     * Создать URL для получения события по ID
     */
    public String getEventByIdStringUrl(Long eventId) {

        return String.format("%s/rest/502/%s/calendar.event.getbyid.json?id=%s", domain, eventByIdToken, eventId);

    }

    /**
     * Получить ответ по запросу к заданному URL
     */
    public String getRequestData(String stringUrl) throws IOException {

        URL requestUrl = new URL(stringUrl);

        HttpURLConnection connection = (HttpURLConnection) requestUrl.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(30000);

        try (InputStreamReader reader = new InputStreamReader(connection.getInputStream())) {

            StringBuilder response = new StringBuilder();

            int read;
            while ((read = reader.read()) != -1) {

                response.append((char) read);

            }

            return response.toString();

        } catch (IOException exception) {

            throw new IOException("Ошибка при подключении к Bitrix API");

        }

    }

}
