package io.Simpl.SimplNewsBot.entrypoints.telegram.config;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;
import org.telegram.telegrambots.meta.api.objects.Update;

/**
 * Класс для обработки входящего события от Telegram-бота
 */
@Getter
public class UpdateReceivedEvent extends ApplicationEvent {

    private final Update update;

    /**
     * Обработать входящее событие от Telegram-бота
     */
    public UpdateReceivedEvent(Object source, Update update) {

        super(source);
        this.update = update;

    }

}
