package com.mpt.journal.service;

import com.mpt.journal.model.TrainingSessionModel;
import java.util.List;
import java.util.Optional;

public interface TrainingSessionService {
    List<TrainingSessionModel> findAllTrainingSessions();
    Optional<TrainingSessionModel> findTrainingSessionById(Long id);
    TrainingSessionModel createTrainingSession(TrainingSessionModel trainingSession);
    TrainingSessionModel updateTrainingSession(TrainingSessionModel trainingSession);
    Void deleteTrainingSession(Long id);
}