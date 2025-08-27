package io.Simpl.SimplNewsBot.entrypoints.telegram.commands.dispatcher;

import io.Simpl.SimplNewsBot.entrypoints.telegram.config.UpdateReceivedEvent;
import io.Simpl.SimplNewsBot.interfaces.ICommandHandler;
import io.Simpl.SimplNewsBot.interfaces.IMessageSender;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.objects.Update;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Маршрутизатор команд. Выполняет передачу выполнения кода в конкретный обработчик в зависимости от команды
 */
@Component
@RequiredArgsConstructor
public class CommandDispatcher implements ApplicationListener<UpdateReceivedEvent> {

    private final IMessageSender IMessageSender;

    private final List<ICommandHandler> handlers;

    private final Map<String, ICommandHandler> commandHandlerMap = new HashMap<>();

    private final Map<String, String> buttonTextToCommandMap = Map.of(
            "Перезапуск", "/start",
            "Новости", "/log",
            "Последние 5 новостей", "/log/latest",
            "Подписаться на получение новостей", "/log/subscribe",
            "Отписаться от получения новостей", "/log/subscribe",
            "События", "/event",
            "События на 7 дней", "/event/latest",
            "Подписаться на получение событий", "/event/subscribe",
            "Отписаться от получения событий", "/event/subscribe",
            "Назад", "/back"
    );

    /**
     * Инициализоровать справочник для связки текстовых команд и их обработчиков
     */
    @PostConstruct
    public void init() {

        for (ICommandHandler handler : handlers) {

            commandHandlerMap.put(handler.getCommand(), handler);

        }

    }

    /**
     * Обработать входящее собщение от Telegram-бота
     */
    @Override
    public void onApplicationEvent(UpdateReceivedEvent event) {

        Update update = event.getUpdate();

        if (!(update.hasMessage() && update.getMessage().hasText())) {

            return;

        }

        Long chatId = update.getMessage().getChatId();
        String messageText = update.getMessage().getText();
        Integer messageId = update.getMessage().getMessageId();

        String command = buttonTextToCommandMap.getOrDefault(messageText, messageText);
        ICommandHandler handler = commandHandlerMap.get(command);

        if (handler != null) {

            try {

                handler.handle(chatId, messageText, update);

                IMessageSender.deleteMessage(chatId, messageId);

            } catch (Exception exception) {

                IMessageSender.sendMessage(chatId, "⚠ Произошла ошибка при выполнении команды. " +
                        "Пожалуйста, обратитесь к системному администратору.");

            }

        } else {

            IMessageSender.sendMessage(chatId, "⚠ Неизвестная команда.");

        }

    }

}
