package io.Simpl.SimplNewsBot.entrypoints.web.controllers;

import io.Simpl.SimplNewsBot.abstracts.AbstractIWebhookController;
import io.Simpl.SimplNewsBot.entrypoints.web.processors.LogWebhookProcessor;
import io.Simpl.SimplNewsBot.models.User;
import io.Simpl.SimplNewsBot.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Обработчик входящих запросов для работы с новостями
 */
@RestController
@RequestMapping("webhook/bitrix/log")
@RequiredArgsConstructor
public class LogIWebhookController extends AbstractIWebhookController {

    private final LogWebhookProcessor logWebhookProcessor;

    private final UserService userService;

    /**
     * Обработать запрос о появлении новости
     */
    @PostMapping("/getLog")
    @Override
    public ResponseEntity<Void> handleGetWebhook(@RequestParam Map<String, String> params) {

        try {

            var message = logWebhookProcessor.processGetLog(params);

            List<User> users = userService.getAllUsers();

            for (User user : users) {

                if (!user.isLogSubscribed()) {

                    continue;

                }

                IMessageSender.sendMessage(user.getChatId(), message);

            }

            return ResponseEntity.ok().build();

        } catch (Exception exception) {

            System.out.println("Ошибка при обработке новости");

            return ResponseEntity.internalServerError().build();

        }

    }

}
