package io.Simpl.SimplNewsBot.services;

import io.Simpl.SimplNewsBot.interfaces.IUserRepository;
import io.Simpl.SimplNewsBot.models.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

/**
 * Сервис для получения записей из базы данных
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final IUserRepository IUserRepository;

    /**
     * Получить всех пользователей
     */
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {

        return IUserRepository.findAll();

    }

    /**
     * Получить пользователя по Id
     */
    @Transactional(readOnly = true)
    public User getUserById(Long id) {

        return IUserRepository.findUserById(id).orElse(null);

    }

    /**
     * Получить пользователя по ChatId
     */
    @Transactional(readOnly = true)
    public User getUserByChatId(Long chatId) {

        return IUserRepository.findUserByChatId(chatId).orElse(null);

    }

    /**
     * Получить пользователя по BitrixId
     */
    @Transactional(readOnly = true)
    public User getUserByBitrixId(Long bitrixId) {

        return IUserRepository.findUserByBitrixId(bitrixId).orElse(null);

    }

    /**
     * Получить пользователя по Username
     */
    @Transactional(readOnly = true)
    public User getUserByUsername(String username) {

        return IUserRepository.findUserByUsername(username).orElse(null);

    }

    /**
     * Сохранить пользователя
     */
    @Transactional
    public void saveUser(User user) {

        IUserRepository.save(user);

    }

}
