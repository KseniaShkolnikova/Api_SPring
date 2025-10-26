package com.mpt.journal.controller.api;

import com.mpt.journal.exception.ResourceNotFoundException;
import com.mpt.journal.model.RoleModel;
import com.mpt.journal.service.RoleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@Tag(name = "Roles", description = "API для управления ролями")
public class RoleApiController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    @Operation(summary = "Получить все роли")
    public ResponseEntity<List<RoleModel>> getAllRoles() {
        List<RoleModel> roles = roleService.findAllRoles();
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить роль по ID")
    public ResponseEntity<RoleModel> getRoleById(@PathVariable Long id) {
        RoleModel role = roleService.findRoleById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Роль с ID " + id + " не найдена"));
        return ResponseEntity.ok(role);
    }

    @PostMapping
    @Operation(summary = "Создать новую роль")
    public ResponseEntity<RoleModel> createRole(@RequestBody RoleModel role) {
        RoleModel savedRole = roleService.createRole(role);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRole);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить роль")
    public ResponseEntity<RoleModel> updateRole(@PathVariable Long id, @RequestBody RoleModel role) {
        role.setId(id);
        RoleModel updatedRole = roleService.updateRole(role);
        if (updatedRole == null) {
            throw new ResourceNotFoundException("Роль с ID " + id + " не найдена");
        }
        return ResponseEntity.ok(updatedRole);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить роль")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        roleService.deleteRole(id);
        return ResponseEntity.noContent().build();
    }
}