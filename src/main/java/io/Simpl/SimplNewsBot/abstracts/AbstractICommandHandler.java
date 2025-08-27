package io.Simpl.SimplNewsBot.abstracts;

import io.Simpl.SimplNewsBot.interfaces.ICommandHandler;
import io.Simpl.SimplNewsBot.interfaces.IMessageSender;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Общий класс для обработчиков команд
 */
public abstract class AbstractICommandHandler implements ICommandHandler {

    @Autowired
    protected IMessageSender IMessageSender;

}
