package com.mpt.journal.repository;

import com.mpt.journal.model.TrainingSessionModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainingSessionRepository extends JpaRepository<TrainingSessionModel, Long> {
}