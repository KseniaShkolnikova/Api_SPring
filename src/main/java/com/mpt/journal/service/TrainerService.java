package com.mpt.journal.service;

import com.mpt.journal.model.TrainerModel;
import java.util.List;
import java.util.Optional;

public interface TrainerService {
    List<TrainerModel> findAllTrainers();
    Optional<TrainerModel> findTrainerById(Long id);
    TrainerModel createTrainer(TrainerModel trainer);
    TrainerModel updateTrainer(TrainerModel trainer);
    Void deleteTrainer(Long id);
}