package io.Simpl.SimplNewsBot.entrypoints.web.controllers;

import io.Simpl.SimplNewsBot.abstracts.AbstractIWebhookController;
import io.Simpl.SimplNewsBot.entrypoints.web.processors.EventWebhookProcessor;
import io.Simpl.SimplNewsBot.models.User;
import io.Simpl.SimplNewsBot.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Обработчик входящих запросов для работы с событиями
 */
@RestController
@RequestMapping("webhook/bitrix/event")
@RequiredArgsConstructor
public class EventIWebhookController extends AbstractIWebhookController {

    private final EventWebhookProcessor eventWebhookProcessor;

    private final UserService userService;

    /**
     * Обработать запрос о появлении события
     */
    @PostMapping("/getEvent")
    @Override
    public ResponseEntity<?> handleGetWebhook(@RequestParam Map<String, String> params) {

        try {

            var message = eventWebhookProcessor.processGetEvent(params);
            var ownerId = eventWebhookProcessor.getCalendarOwnerId(params);

            List<User> users = userService.getAllUsers();

            for (User user : users) {

                if (!user.isEventSubscribed()) {

                    continue;

                }

                if (user.getBitrixId() != ownerId) {

                    continue;

                }

                IMessageSender.sendMessage(user.getChatId(), message);

            }

            return ResponseEntity.ok().build();

        } catch (Exception exception) {

            System.out.println("Ошибка при обработке события");

            return ResponseEntity.internalServerError().build();

        }

    }

}
