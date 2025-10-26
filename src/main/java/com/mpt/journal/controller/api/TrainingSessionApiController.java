package com.mpt.journal.controller.api;

import com.mpt.journal.dto.TrainingSessionDTO;
import com.mpt.journal.exception.ResourceNotFoundException;
import com.mpt.journal.model.TrainingSessionModel;
import com.mpt.journal.model.TrainerModel;
import com.mpt.journal.service.TrainingSessionService;
import com.mpt.journal.service.TrainerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/training-sessions")
@Tag(name = "Training Sessions", description = "API для управления тренировками")
public class TrainingSessionApiController {

    @Autowired
    private TrainingSessionService trainingSessionService;

    @Autowired
    private TrainerService trainerService;

    @GetMapping
    @Operation(summary = "Получить все тренировки")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<List<TrainingSessionDTO>> getAllTrainingSessions() {
        List<TrainingSessionModel> sessions = trainingSessionService.findAllTrainingSessions();
        List<TrainingSessionDTO> sessionDTOs = sessions.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(sessionDTOs);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить тренировку по ID")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MODERATOR')")
    public ResponseEntity<TrainingSessionDTO> getTrainingSessionById(@PathVariable Long id) {
        TrainingSessionModel session = trainingSessionService.findTrainingSessionById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тренировка с ID " + id + " не найдена"));
        return ResponseEntity.ok(convertToDTO(session));
    }

    @PostMapping
    @Operation(summary = "Создать новую тренировку")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TrainingSessionDTO> createTrainingSession(@Valid @RequestBody TrainingSessionDTO sessionDTO) {
        if (sessionDTO.getTrainerId() == null) {
            throw new ValidationException("Тренер обязателен");
        }

        TrainerModel trainer = trainerService.findTrainerById(sessionDTO.getTrainerId())
                .orElseThrow(() -> new ResourceNotFoundException("Тренер с ID " + sessionDTO.getTrainerId() + " не найден"));

        TrainingSessionModel session = convertToEntity(sessionDTO);
        TrainingSessionModel savedSession = trainingSessionService.createTrainingSession(session);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(savedSession));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить тренировку")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<TrainingSessionDTO> updateTrainingSession(@PathVariable Long id, @Valid @RequestBody TrainingSessionDTO sessionDTO) {
        TrainingSessionModel existingSession = trainingSessionService.findTrainingSessionById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тренировка с ID " + id + " не найдена"));

        if (sessionDTO.getTrainerId() == null) {
            throw new ValidationException("Тренер обязателен");
        }

        TrainerModel trainer = trainerService.findTrainerById(sessionDTO.getTrainerId())
                .orElseThrow(() -> new ResourceNotFoundException("Тренер с ID " + sessionDTO.getTrainerId() + " не найден"));

        TrainingSessionModel session = convertToEntity(sessionDTO);
        session.setId(id);
        TrainingSessionModel updatedSession = trainingSessionService.updateTrainingSession(session);
        return ResponseEntity.ok(convertToDTO(updatedSession));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить тренировку")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTrainingSession(@PathVariable Long id) {
        TrainingSessionModel existingSession = trainingSessionService.findTrainingSessionById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Тренировка с ID " + id + " не найдена"));

        trainingSessionService.deleteTrainingSession(id);
        return ResponseEntity.ok().build();
    }

    private TrainingSessionDTO convertToDTO(TrainingSessionModel session) {
        TrainingSessionDTO dto = new TrainingSessionDTO();
        dto.setId(session.getId());
        dto.setName(session.getName());
        dto.setDate(session.getDate());
        dto.setTime(session.getTime());
        dto.setDuration(session.getDuration());
        dto.setType(session.getType());
        dto.setTrainerId(session.getTrainer().getId());
        return dto;
    }

    private TrainingSessionModel convertToEntity(TrainingSessionDTO dto) {
        TrainingSessionModel session = new TrainingSessionModel();
        session.setName(dto.getName());
        session.setDate(dto.getDate());
        session.setTime(dto.getTime());
        session.setDuration(dto.getDuration());
        session.setType(dto.getType());

        TrainerModel trainer = new TrainerModel();
        trainer.setId(dto.getTrainerId());
        session.setTrainer(trainer);

        return session;
    }
}