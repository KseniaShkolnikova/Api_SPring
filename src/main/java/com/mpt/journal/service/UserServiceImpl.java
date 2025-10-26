package com.mpt.journal.service;

import com.mpt.journal.model.RoleModel;
import com.mpt.journal.model.UserModel;
import com.mpt.journal.repository.UserRepository;
import com.mpt.journal.service.RoleService;
import com.mpt.journal.service.UserService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleService roleService;

    @PostConstruct
    public void createAdminUser() {
        if (userRepository.findByUsername("admin").isEmpty()) {
            UserModel admin = new UserModel();
            admin.setUsername("admin");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));

            Set<RoleModel> roles = new HashSet<>();
            admin.setRoles(roles);

            userRepository.save(admin);
            logger.info("Создан администратор с зашифрованным паролем");
        }
    }

    @Override
    public List<UserModel> findAllUsers() {
        logger.info("Получение всех пользователей");
        return userRepository.findAll();
    }

    @Override
    public Optional<UserModel> findUserById(Long id) {
        logger.info("Получение пользователя по ID: {}", id);
        return userRepository.findById(id);
    }

    @Override
    public UserModel createUser(UserModel user) {
        logger.info("Создание пользователя: {}", user.getUsername());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public UserModel updateUser(UserModel user) {
        logger.info("Обновление пользователя с ID: {}", user.getId());
        if (userRepository.existsById(user.getId())) {
            return userRepository.save(user);
        }
        return null;
    }

    @Override
    public Void deleteUser(Long id) {
        logger.info("Удаление пользователя с ID: {}", id);
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        }
        return null;
    }

    @Override
    public Boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public Boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
}