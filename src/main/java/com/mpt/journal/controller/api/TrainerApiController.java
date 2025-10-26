package com.mpt.journal.controller.api;

import com.mpt.journal.dto.TrainerDTO;
import com.mpt.journal.exception.ResourceNotFoundException;
import com.mpt.journal.model.TrainerModel;
import com.mpt.journal.service.TrainerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/trainers")
@Tag(name = "Trainers", description = "API для управления тренерами")
public class TrainerApiController {

    @Autowired
    private TrainerService trainerService;

    @GetMapping
    @Operation(summary = "Получить всех тренеров")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<List<TrainerDTO>> getAllTrainers() {
        List<TrainerModel> trainers = trainerService.findAllTrainers();
        List<TrainerDTO> trainerDTOs = trainers.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(trainerDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить тренера по ID")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<TrainerDTO> getTrainerById(@PathVariable Long id) {
        TrainerModel trainer = trainerService.findTrainerById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тренер с ID " + id + " не найден"));
        return ResponseEntity.ok(convertToDTO(trainer));
    }

    @PostMapping
    @Operation(summary = "Создать нового тренера")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TrainerDTO> createTrainer(@Valid @RequestBody TrainerDTO trainerDTO) {
        TrainerModel trainer = convertToEntity(trainerDTO);
        TrainerModel savedTrainer = trainerService.createTrainer(trainer);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedTrainer));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить тренера")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TrainerDTO> updateTrainer(@PathVariable Long id, @Valid @RequestBody TrainerDTO trainerDTO) {
        TrainerModel existingTrainer = trainerService.findTrainerById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тренер с ID " + id + " не найден"));

        TrainerModel trainer = convertToEntity(trainerDTO);
        trainer.setId(id);
        TrainerModel updatedTrainer = trainerService.updateTrainer(trainer);
        return ResponseEntity.ok(convertToDTO(updatedTrainer));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить тренера")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTrainer(@PathVariable Long id) {
        TrainerModel existingTrainer = trainerService.findTrainerById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тренер с ID " + id + " не найден"));

        trainerService.deleteTrainer(id);
        return ResponseEntity.ok().build();
    }

    private TrainerDTO convertToDTO(TrainerModel trainer) {
        TrainerDTO dto = new TrainerDTO();
        dto.setId(trainer.getId());
        dto.setName(trainer.getName());
        dto.setMiddleName(trainer.getMiddleName());
        dto.setSurname(trainer.getSurname());
        dto.setQualification(trainer.getQualification());
        dto.setPlace(trainer.getPlace());
        dto.setGender(trainer.getGender());
        return dto;
    }

    private TrainerModel convertToEntity(TrainerDTO dto) {
        TrainerModel trainer = new TrainerModel();
        trainer.setName(dto.getName());
        trainer.setMiddleName(dto.getMiddleName());
        trainer.setSurname(dto.getSurname());
        trainer.setQualification(dto.getQualification());
        trainer.setPlace(dto.getPlace());
        trainer.setGender(dto.getGender());
        return trainer;
    }
}