package com.mpt.journal.service;

import com.mpt.journal.model.TrainerModel;
import com.mpt.journal.repository.TrainerRepository;
import com.mpt.journal.service.TrainerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TrainerServiceImpl implements TrainerService {

    private static final Logger logger = LoggerFactory.getLogger(TrainerServiceImpl.class);

    @Autowired
    private TrainerRepository trainerRepository;

    @Override
    public List<TrainerModel> findAllTrainers() {
        logger.info("Получение всех тренеров");
        return trainerRepository.findAll();
    }

    @Override
    public Optional<TrainerModel> findTrainerById(Long id) {
        logger.info("Получение тренера по ID: {}", id);
        return trainerRepository.findById(id);
    }

    @Override
    public TrainerModel createTrainer(TrainerModel trainer) {
        logger.info("Создание тренера: {}", trainer.getName());
        return trainerRepository.save(trainer);
    }

    @Override
    public TrainerModel updateTrainer(TrainerModel trainer) {
        logger.info("Обновление тренера с ID: {}", trainer.getId());
        if (trainerRepository.existsById(trainer.getId())) {
            return trainerRepository.save(trainer);
        }
        return null;
    }

    @Override
    public Void deleteTrainer(Long id) {
        logger.info("Удаление тренера с ID: {}", id);
        if (trainerRepository.existsById(id)) {
            trainerRepository.deleteById(id);
        }
        return null;
    }
}