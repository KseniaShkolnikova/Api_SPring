package com.mpt.journal.dto;

import jakarta.validation.constraints.*;
import java.util.Date;
import java.util.Set;

public class ClientDTO {
    private Long id;

    @NotBlank(message = "Имя обязательно")
    @Size(min = 2, max = 50, message = "Имя должно быть от 2 до 50 символов")
    private String name;

    @Min(value = 16, message = "Возраст должен быть не менее 16 лет")
    @Max(value = 100, message = "Возраст должен быть не более 100 лет")
    private Integer age;

    @Email(message = "Некорректный формат email")
    private String email;

    @NotBlank(message = "Телефон обязателен")
    @Pattern(regexp = "^89\\d{9}$", message = "Телефон должен начинаться с 89 и содержать 11 цифр")
    private String phone;

    private Date registrationDate;
    private Set<Long> subscriptionIds;

    public ClientDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public Date getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(Date registrationDate) { this.registrationDate = registrationDate; }
    public Set<Long> getSubscriptionIds() { return subscriptionIds; }
    public void setSubscriptionIds(Set<Long> subscriptionIds) { this.subscriptionIds = subscriptionIds; }
}