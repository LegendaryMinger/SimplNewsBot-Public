package io.Simpl.SimplNewsBot.interfaces;

import org.springframework.http.ResponseEntity;

import java.util.Map;

/**
 * Общий интерфейс для обработчиков входящих запросов
 */
public interface IWebhookController {

    /**
     * Обработать входящий запрос
     */
    ResponseEntity<?> handleGetWebhook(Map<String, String> params);

}
