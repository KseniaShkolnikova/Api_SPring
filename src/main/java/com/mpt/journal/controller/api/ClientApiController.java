package com.mpt.journal.controller.api;

import com.mpt.journal.dto.ClientDTO;
import com.mpt.journal.exception.ResourceNotFoundException;
import com.mpt.journal.model.ClientModel;
import com.mpt.journal.model.SubscriptionModel;
import com.mpt.journal.service.ClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/clients")
@Tag(name = "Clients", description = "API для управления клиентами")
public class ClientApiController {

    @Autowired
    private ClientService clientService;

    @GetMapping
    @Operation(summary = "Получить всех клиентов")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<List<ClientDTO>> getAllClients() {
        List<ClientModel> clients = clientService.findAllClients();
        List<ClientDTO> clientDTOs = clients.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(clientDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить клиента по ID")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<ClientDTO> getClientById(@PathVariable Long id) {
        ClientModel client = clientService.findClientById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Клиент с ID " + id + " не найден"));
        return ResponseEntity.ok(convertToDTO(client));
    }

    @PostMapping
    @Operation(summary = "Создать нового клиента")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClientDTO> createClient(@Valid @RequestBody ClientDTO clientDTO) {
        ClientModel client = convertToEntity(clientDTO);

        if (clientDTO.getSubscriptionIds() != null && !clientDTO.getSubscriptionIds().isEmpty()) {
            Set<SubscriptionModel> subscriptions = clientDTO.getSubscriptionIds().stream()
                    .map(subscriptionId -> {
                        SubscriptionModel subscription = new SubscriptionModel();
                        subscription.setId(subscriptionId);
                        return subscription;
                    })
                    .collect(Collectors.toSet());
            client.setSubscriptions(subscriptions);
        }

        ClientModel savedClient = clientService.createClient(client);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedClient));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить клиента")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ClientDTO> updateClient(@PathVariable Long id, @Valid @RequestBody ClientDTO clientDTO) {
        ClientModel existingClient = clientService.findClientById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Клиент с ID " + id + " не найден"));

        ClientModel client = convertToEntity(clientDTO);
        client.setId(id);

        if (clientDTO.getSubscriptionIds() != null) {
            Set<SubscriptionModel> subscriptions = clientDTO.getSubscriptionIds().stream()
                    .map(subscriptionId -> {
                        SubscriptionModel subscription = new SubscriptionModel();
                        subscription.setId(subscriptionId);
                        return subscription;
                    })
                    .collect(Collectors.toSet());
            client.setSubscriptions(subscriptions);
        }

        ClientModel updatedClient = clientService.updateClient(client);
        return ResponseEntity.ok(convertToDTO(updatedClient));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить клиента")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        ClientModel existingClient = clientService.findClientById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Клиент с ID " + id + " не найден"));

        clientService.deleteClient(id);
        return ResponseEntity.ok().build();
    }

    private ClientDTO convertToDTO(ClientModel client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setName(client.getName());
        dto.setAge(client.getAge());
        dto.setEmail(client.getEmail());
        dto.setPhone(client.getPhone());
        dto.setRegistrationDate(client.getRegistrationDate());

        if (client.getSubscriptions() != null) {
            Set<Long> subscriptionIds = client.getSubscriptions().stream()
                    .map(SubscriptionModel::getId)
                    .collect(Collectors.toSet());
            dto.setSubscriptionIds(subscriptionIds);
        }

        return dto;
    }

    private ClientModel convertToEntity(ClientDTO dto) {
        ClientModel client = new ClientModel();
        client.setName(dto.getName());
        client.setAge(dto.getAge());
        client.setEmail(dto.getEmail());
        client.setPhone(dto.getPhone());
        client.setRegistrationDate(dto.getRegistrationDate());
        return client;
    }
}