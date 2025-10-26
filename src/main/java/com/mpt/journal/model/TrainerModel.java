package com.mpt.journal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trainer")
public class TrainerModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Имя не может быть пустым")
    @Size(min = 2, max = 100, message = "Имя должно быть от 2 до 100 символов")
    private String name;

    @Size(max = 100, message = "Отчество должно быть до 100 символов")
    private String middleName;

    @Size(max = 100, message = "Фамилия должна быть до 100 символов")
    private String surname;

    @Size(max = 200, message = "Квалификация должна быть до 200 символов")
    private String qualification;

    @Size(max = 200, message = "Место работы должно быть до 200 символов")
    private String place;

    @NotBlank(message = "Пол не может быть пустым")
    @Size(max = 50, message = "Пол должен быть до 50 символов")
    private String gender;

    @JsonIgnore
    @OneToMany(mappedBy = "trainer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TrainingSessionModel> trainingSessions = new ArrayList<>();

    public TrainerModel() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getQualification() { return qualification; }
    public void setQualification(String qualification) { this.qualification = qualification; }
    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public List<TrainingSessionModel> getTrainingSessions() { return trainingSessions; }
    public void setTrainingSessions(List<TrainingSessionModel> trainingSessions) { this.trainingSessions = trainingSessions; }
}