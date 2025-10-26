package com.mpt.journal.service;

import com.mpt.journal.model.TrainingSessionModel;
import com.mpt.journal.repository.TrainingSessionRepository;
import com.mpt.journal.service.TrainingSessionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TrainingSessionServiceImpl implements TrainingSessionService {

    private static final Logger logger = LoggerFactory.getLogger(TrainingSessionServiceImpl.class);

    @Autowired
    private TrainingSessionRepository trainingSessionRepository;

    @Override
    public List<TrainingSessionModel> findAllTrainingSessions() {
        logger.info("Получение всех тренировок");
        return trainingSessionRepository.findAll();
    }

    @Override
    public Optional<TrainingSessionModel> findTrainingSessionById(Long id) {
        logger.info("Получение тренировки по ID: {}", id);
        return trainingSessionRepository.findById(id);
    }

    @Override
    public TrainingSessionModel createTrainingSession(TrainingSessionModel trainingSession) {
        logger.info("Создание тренировки: {}", trainingSession.getName());
        return trainingSessionRepository.save(trainingSession);
    }

    @Override
    public TrainingSessionModel updateTrainingSession(TrainingSessionModel trainingSession) {
        logger.info("Обновление тренировки с ID: {}", trainingSession.getId());
        if (trainingSessionRepository.existsById(trainingSession.getId())) {
            return trainingSessionRepository.save(trainingSession);
        }
        return null;
    }

    @Override
    public Void deleteTrainingSession(Long id) {
        logger.info("Удаление тренировки с ID: {}", id);
        if (trainingSessionRepository.existsById(id)) {
            trainingSessionRepository.deleteById(id);
        }
        return null;
    }
}