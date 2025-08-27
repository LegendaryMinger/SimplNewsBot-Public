package io.Simpl.SimplNewsBot.services;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import io.Simpl.SimplNewsBot.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Сервис для работы при запуске или перезагрузке бота
 */
@Service
@RequiredArgsConstructor
public class StartService {

    private final BitrixApiService bitrixApiService;

    private final UserService userService;

    private final String WELCOME_TEXT_MESSAGE = "⭐ Добро пожаловать в SimplNewsBot! \n\n" +
            "Выберите действие с помощью кнопок ниже или введите команду вручную";

    private final String VERIFY_ERROR_MESSAGE = "⛔ Не удалось идентифицировать пользователя! \n\n" +
            "Проверьте привязку Telegram на портале";

    /**
     * Получить сообщение об успешной валидации
     */
    public String getWelcomeMessage() {

        return WELCOME_TEXT_MESSAGE;

    }

    /**
     * Получить сообщение о неудачной валидации
     */
    public String getVerifyErrorMessage() {

        return VERIFY_ERROR_MESSAGE;

    }

    /**
     * Пройти процесс валидации
     */
    public boolean verifyUser(Long chatId, String username) throws IOException {

        try {

            String requestStringUrl = bitrixApiService.getUserStringUrl(username);
            String response = bitrixApiService.getRequestData(requestStringUrl);

            JsonParser jsonParser = new JsonParser();
            JsonArray jsonArray = jsonParser.parse(response)
                    .getAsJsonObject()
                    .get("result")
                    .getAsJsonArray();

            if (jsonArray.isEmpty()) {

                return false;

            }

            long bitrixId = jsonArray
                    .get(0)
                    .getAsJsonObject()
                    .get("ID")
                    .getAsLong();

            User user = Optional
                    .ofNullable(userService.getUserByUsername(username))
                    .orElse(new User());

            user.setChatId(chatId);
            user.setBitrixId(bitrixId);
            user.setUsername(username);

            userService.saveUser(user);

            return true;

        } catch (Exception exception) {

            throw new RuntimeException("Ошибка при валидации пользователя");
        }

    }

}
