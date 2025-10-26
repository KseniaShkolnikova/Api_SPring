package com.mpt.journal.dto;

import jakarta.validation.constraints.*;

public class SubscriptionDTO {
    private Long id;

    @NotBlank(message = "Название не может быть пустым")
    @Size(min = 2, max = 100, message = "Название должно быть от 2 до 100 символов")
    private String name;

    @Min(value = 1000, message = "Цена должна быть не менее 1000")
    @Max(value = 100000, message = "Цена должна быть не более 100000")
    private float price;

    @NotBlank(message = "Срок не может быть пустым")
    private String term;

    @NotBlank(message = "Категория не может быть пустой")
    private String category;

    @NotBlank(message = "Описание не может быть пустым")
    @Size(min = 5, max = 500, message = "Описание должно быть от 5 до 500 символов")
    private String description;

    private boolean isTrainer;

    public SubscriptionDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean getIsTrainer() { return isTrainer; }
    public void setIsTrainer(boolean isTrainer) { this.isTrainer = isTrainer; }
}