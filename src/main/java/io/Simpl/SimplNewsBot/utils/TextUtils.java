package io.Simpl.SimplNewsBot.utils;

/**
 * Утилиты для работы с текстом
 */
public class TextUtils {

    private TextUtils() {}

    /**
     * Очистить текст от лишних символов
     */
    public static String getFormattedContentString(String unformattedContent) {

        if (unformattedContent == null || unformattedContent.isBlank()) {

            return "";

        }

        return unformattedContent
                .replaceAll("\\[/?(B|P|SIZE=\\d+pt|SIZE|IMG( WIDTH=\\d+)?( HEIGHT=\\d+)?|IMG|LIST|\\*|DISK FILE ID=\\d+)]", "")
                .replaceAll("\\[USER=\\d+](.*?)\\[/USER]", "$1")
                .replaceAll("\\[URL=(.*?)](.*?)\\[/URL]", "$2 ($1)")
                .replaceAll("\\[/?(URL|IMG|DISK|LIST|COLOR|\\*)[^]]*]", "")
                .replaceAll("https?://lh7-rt\\.googleusercontent\\.com/docsz/\\S+", "")
                .replaceAll("https?://\\S+\\.(jpg|jpeg|png|gif)", "")
                .replaceAll("(?i)([:;]-?\\)|:idea:|8-\\))", "")
                .replaceAll("(?m)^[\\s\\u00A0]*\\n", "")
                .replaceAll("\\r\\n", "\n\n")
                .replaceAll("\\n{2,}", "\n\n")
                .trim();

    }

    /**
     * Задать стиль Italic
     */
    public static String getItalicContentString(String unformattedContent) {

        String[] messageParagraphs = unformattedContent.split("\\n\\n");
        StringBuilder stringBuilder = new StringBuilder();

        for (String messageParagraph : messageParagraphs) {

            stringBuilder
                    .append("<i>")
                    .append(messageParagraph)
                    .append("</i>")
                    .append("\n\n");

        }

        return stringBuilder.toString().trim();

    }

    /**
     * Получить строку для разделения сообщений
     */
    public static String getDividerString(char symbol, int length) {

        return String.valueOf(symbol).repeat(length);

    }

}
