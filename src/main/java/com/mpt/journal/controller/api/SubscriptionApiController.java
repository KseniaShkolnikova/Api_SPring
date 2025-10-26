package com.mpt.journal.controller.api;

import com.mpt.journal.dto.SubscriptionDTO;
import com.mpt.journal.exception.ResourceNotFoundException;
import com.mpt.journal.model.SubscriptionModel;
import com.mpt.journal.service.SubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/subscriptions")
@Tag(name = "Subscriptions", description = "API для управления абонементами")
public class SubscriptionApiController {

    @Autowired
    private SubscriptionService subscriptionService;

    @GetMapping
    @Operation(summary = "Получить все абонементы")
    public ResponseEntity<List<SubscriptionDTO>> getAllSubscriptions() {
        List<SubscriptionModel> subscriptions = subscriptionService.findAllSubscriptions();
        List<SubscriptionDTO> subscriptionDTOs = subscriptions.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(subscriptionDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить абонемент по ID")
    public ResponseEntity<SubscriptionDTO> getSubscriptionById(@PathVariable Long id) {
        SubscriptionModel subscription = subscriptionService.findSubscriptionById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Абонемент с ID " + id + " не найден"));
        return ResponseEntity.ok(convertToDTO(subscription));
    }

    @PostMapping
    @Operation(summary = "Создать новый абонемент")
    public ResponseEntity<SubscriptionDTO> createSubscription(@Valid @RequestBody SubscriptionDTO subscriptionDTO) {
        SubscriptionModel subscription = convertToEntity(subscriptionDTO);
        SubscriptionModel savedSubscription = subscriptionService.createSubscription(subscription);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedSubscription));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить абонемент")
    public ResponseEntity<SubscriptionDTO> updateSubscription(@PathVariable Long id, @Valid @RequestBody SubscriptionDTO subscriptionDTO) {
        SubscriptionModel existingSubscription = subscriptionService.findSubscriptionById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Абонемент с ID " + id + " не найден"));

        SubscriptionModel subscription = convertToEntity(subscriptionDTO);
        subscription.setId(id);
        SubscriptionModel updatedSubscription = subscriptionService.updateSubscription(subscription);
        return ResponseEntity.ok(convertToDTO(updatedSubscription));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить абонемент")
    public ResponseEntity<Void> deleteSubscription(@PathVariable Long id) {
        SubscriptionModel existingSubscription = subscriptionService.findSubscriptionById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Абонемент с ID " + id + " не найден"));

        subscriptionService.deleteSubscription(id);
        return ResponseEntity.ok().build();
    }

    private SubscriptionDTO convertToDTO(SubscriptionModel subscription) {
        SubscriptionDTO dto = new SubscriptionDTO();
        dto.setId(subscription.getId());
        dto.setName(subscription.getName());
        dto.setPrice(subscription.getPrice());
        dto.setTerm(subscription.getTerm());
        dto.setCategory(subscription.getCategory());
        dto.setDescription(subscription.getDescription());
        dto.setIsTrainer(subscription.getIsTrainer());
        return dto;
    }

    private SubscriptionModel convertToEntity(SubscriptionDTO dto) {
        SubscriptionModel subscription = new SubscriptionModel();
        subscription.setName(dto.getName());
        subscription.setPrice(dto.getPrice());
        subscription.setTerm(dto.getTerm());
        subscription.setCategory(dto.getCategory());
        subscription.setDescription(dto.getDescription());
        subscription.setIsTrainer(dto.getIsTrainer());
        return subscription;
    }
}