package com.mpt.journal.repository;

import com.mpt.journal.model.TrainerModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainerRepository extends JpaRepository<TrainerModel, Long> {
}