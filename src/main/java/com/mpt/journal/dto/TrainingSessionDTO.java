package com.mpt.journal.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TrainingSessionDTO {
    private Long id;

    @NotBlank(message = "Название тренировки обязательно")
    @Size(min = 2, max = 100, message = "Название тренировки должно быть от 2 до 100 символов")
    private String name;

    @NotNull(message = "Дата тренировки не может быть пустой")
    @FutureOrPresent(message = "Дата тренировки не может быть в прошлом")
    private LocalDate date;

    @NotBlank(message = "Время тренировки не может быть пустым")
    @Pattern(regexp = "^(0?[0-9]|1[0-9]|2[0-3]):[0-5][0-9]$", message = "Время должно быть в формате HH:mm (например, 9:30 или 14:00)")
    private String time;

    @NotNull(message = "Длительность не может быть пустой")
    @Min(value = 1, message = "Длительность должна быть положительной")
    @Max(value = 480, message = "Длительность не может превышать 8 часов")
    private Integer duration;

    @NotBlank(message = "Тип тренировки не может быть пустым")
    @Size(min = 2, max = 100, message = "Тип тренировки должен быть от 2 до 100 символов")
    private String type;

    @NotNull(message = "Тренер обязателен")
    private Long trainerId;

    public TrainingSessionDTO() {}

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
    public Long getTrainerId() { return trainerId; }
    public void setTrainerId(Long trainerId) { this.trainerId = trainerId; }
}