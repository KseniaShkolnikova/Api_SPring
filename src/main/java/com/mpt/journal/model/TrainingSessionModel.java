package com.mpt.journal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "training_session")
public class TrainingSessionModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название тренировки обязательно")
    @Size(min = 2, max = 100, message = "Название тренировки должно быть от 2 до 100 символов")
    private String name;

    @NotNull(message = "Дата тренировки не может быть пустой")
    private LocalDate date;

    @NotNull(message = "Время тренировки не может быть пустым")
    private String time;

    @NotNull(message = "Длительность не может быть пустой")
    @Min(value = 1, message = "Длительность должна быть положительной")
    private Integer duration;

    @NotBlank(message = "Тип тренировки не может быть пустым")
    @Size(min = 2, max = 100, message = "Тип тренировки должен быть от 2 до 100 символов")
    private String type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trainer_id", nullable = false)
    @NotNull(message = "Тренер обязателен")
    private TrainerModel trainer;

    public TrainingSessionModel() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public TrainerModel getTrainer() { return trainer; }
    public void setTrainer(TrainerModel trainer) { this.trainer = trainer; }

}