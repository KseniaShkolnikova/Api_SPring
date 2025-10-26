package com.mpt.journal.service;

import com.mpt.journal.model.UserModel;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<UserModel> findAllUsers();
    Optional<UserModel> findUserById(Long id);
    UserModel createUser(UserModel user);
    UserModel updateUser(UserModel user);
    Void deleteUser(Long id);
    Boolean existsByUsername(String username);
    Boolean existsByEmail(String email);
}