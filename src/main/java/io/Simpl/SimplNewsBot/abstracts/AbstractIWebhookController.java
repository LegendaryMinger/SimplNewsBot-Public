package io.Simpl.SimplNewsBot.abstracts;

import io.Simpl.SimplNewsBot.interfaces.IWebhookController;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Общий класс для обработчиков входящих запросов
 */
public abstract class AbstractIWebhookController implements IWebhookController {

    @Autowired
    protected io.Simpl.SimplNewsBot.interfaces.IMessageSender IMessageSender;

}
