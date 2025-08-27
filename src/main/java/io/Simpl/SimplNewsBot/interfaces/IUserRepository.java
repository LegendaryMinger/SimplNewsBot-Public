package io.Simpl.SimplNewsBot.interfaces;

import io.Simpl.SimplNewsBot.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Общий интерфейс для работы с базой данных
 */
@Repository
public interface IUserRepository extends JpaRepository<User, Long> {

    /**
     * Получить пользователя по Id
     */
    Optional<User> findUserById(Long id);

    /**
     * Получить пользователя по ChatId
     */
    Optional<User> findUserByChatId(Long chatId);

    /**
     * Получить пользователя по BitrixId
     */
    Optional<User> findUserByBitrixId(Long bitrixId);

    /**
     * Получить пользователя по Username
     */
    Optional<User> findUserByUsername(String username);

}
