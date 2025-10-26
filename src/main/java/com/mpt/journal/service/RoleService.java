package com.mpt.journal.service;

import com.mpt.journal.model.RoleModel;
import java.util.List;
import java.util.Optional;

public interface RoleService {
    List<RoleModel> findAllRoles();
    Optional<RoleModel> findRoleById(Long id);
    RoleModel createRole(RoleModel role);
    RoleModel updateRole(RoleModel role);
    Void deleteRole(Long id);
}