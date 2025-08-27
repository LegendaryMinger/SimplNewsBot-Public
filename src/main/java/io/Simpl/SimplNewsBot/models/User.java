package io.Simpl.SimplNewsBot.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

/**
 * Пользователь
 */
@Getter
@Setter
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "chat_id")
    private Long chatId;

    @Column(name = "bitrix_id")
    private Long bitrixId;

    @Column(name = "username")
    private String username;

    @Column(name = "is_log_subscribed")
    private boolean isLogSubscribed;

    @Column(name = "is_event_subscribed")
    private boolean isEventSubscribed;

}
