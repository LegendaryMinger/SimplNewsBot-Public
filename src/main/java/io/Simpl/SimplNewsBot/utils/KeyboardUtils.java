package io.Simpl.SimplNewsBot.utils;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

/**
 * Утилиты для работы с клавиатурой
 */
public class KeyboardUtils {

    private KeyboardUtils() {}

    /**
     * Получить клавиатуру для стартового меню
     */
    public static ReplyKeyboardMarkup getMainMenuKeyboard() {

        KeyboardRow keyboardRow = new KeyboardRow();

        keyboardRow.add("Перезапуск");
        keyboardRow.add("Новости");
        keyboardRow.add("События");

        List<KeyboardRow> keyboardRows = new ArrayList<>();
        keyboardRows.add(keyboardRow);

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(keyboardRows);

        return replyKeyboardMarkup;

    }

    /**
     * Получить клавиатуру для меню раздела новостей
     */
    public static ReplyKeyboardMarkup getLogMenuKeyboard(boolean isSubscribed) {

        KeyboardRow keyboardRowBack = new KeyboardRow();
        keyboardRowBack.add("Назад");

        KeyboardRow keyboardRowGetLatest = new KeyboardRow();
        keyboardRowGetLatest.add("Последние 5 новостей");

        KeyboardRow keyboardRowSetSubscribe= new KeyboardRow();
        if (isSubscribed) {

            keyboardRowSetSubscribe.add("Отписаться от получения новостей");

        } else {

            keyboardRowSetSubscribe.add("Подписаться на получение новостей");

        }

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(List.of(keyboardRowBack, keyboardRowGetLatest, keyboardRowSetSubscribe));

        return replyKeyboardMarkup;

    }

    /**
     * Получить клавиатуру для меню раздела событий
     */
    public static ReplyKeyboardMarkup getEventMenuKeyboard(boolean isSubscribed) {

        KeyboardRow keyboardRowBack = new KeyboardRow();
        keyboardRowBack.add("Назад");

        KeyboardRow keyboardRowGetLatest = new KeyboardRow();
        keyboardRowGetLatest.add("События на 7 дней");

        KeyboardRow keyboardRowSetSubscribe= new KeyboardRow();
        if (isSubscribed) {

            keyboardRowSetSubscribe.add("Отписаться от получения событий");

        } else {

            keyboardRowSetSubscribe.add("Подписаться на получение событий");

        }

        ReplyKeyboardMarkup replyKeyboardMarkup = new ReplyKeyboardMarkup();
        replyKeyboardMarkup.setResizeKeyboard(true);
        replyKeyboardMarkup.setKeyboard(List.of(keyboardRowBack, keyboardRowGetLatest, keyboardRowSetSubscribe));

        return replyKeyboardMarkup;

    }

}
