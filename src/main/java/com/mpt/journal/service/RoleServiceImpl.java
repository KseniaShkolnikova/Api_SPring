package com.mpt.journal.service;

import com.mpt.journal.model.RoleModel;
import com.mpt.journal.repository.RoleRepository;
import com.mpt.journal.service.RoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    private static final Logger logger = LoggerFactory.getLogger(RoleServiceImpl.class);

    @Autowired
    private RoleRepository roleRepository;

    @Transactional(readOnly = true)
    @Override
    public List<RoleModel> findAllRoles() {
        logSecurityContext("findAllRoles");
        return roleRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<RoleModel> findRoleById(Long id) {
        logSecurityContext("findRoleById");
        return roleRepository.findById(id);
    }

    @Transactional
    @Override
    public RoleModel createRole(RoleModel role) {
        logSecurityContext("createRole");
        return roleRepository.save(role);
    }

    @Transactional
    @Override
    public RoleModel updateRole(RoleModel role) {
        logSecurityContext("updateRole");
        if (!roleRepository.existsById(role.getId())) {
            return null;
        }
        return roleRepository.save(role);
    }

    @Transactional
    @Override
    public Void deleteRole(Long id) {
        logSecurityContext("deleteRole");
        if (!roleRepository.existsById(id)) {
            return null;
        }
        roleRepository.deleteById(id);
        return null;
    }

    private void logSecurityContext(String method) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth != null ? auth.getName() : "ANONYMOUS";
        logger.info("[SYNC] {} | Пользователь: {} | Поток: {}", method, username, Thread.currentThread().getName());
    }
}