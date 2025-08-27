package io.Simpl.SimplNewsBot.utils;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Утилиты для работы с форматами дат
 */
public class FormatUtils {

    private FormatUtils() {}

    private static final String[] DATE_TIME_PATTERNS = { "dd.MM.yyyy HH:mm", "dd.MM.yyyy HH:mm:ss" };

    /**
     * Получить дату в формате LocalDateTime
     */
    public static String getFormattedLocalDateTime(String unformattedDate) {

        for (String dateTimePattern : DATE_TIME_PATTERNS) {

            try {

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateTimePattern);
                LocalDateTime dateTime = LocalDateTime.parse(unformattedDate, formatter);

                return dateTime.format(formatter);

            } catch (Exception ignored) {}
        }

        throw new IllegalArgumentException("Ошибка при форматировании даты");

    }

    /**
     * Получить дату в формате OffsetDateTime
     */
    public static String getFormattedOffsetDateTime(String unformattedDate) {

        for (String dateTimePattern : DATE_TIME_PATTERNS) {

            try {

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateTimePattern);
                OffsetDateTime dateTime = OffsetDateTime.parse(unformattedDate);

                return dateTime.format(formatter);

            } catch (Exception ignored) {}
        }

        throw new IllegalArgumentException("Ошибка при форматировании даты");

    }

}
