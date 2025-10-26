package com.mpt.journal.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "client")
public class ClientModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private String phone;
    @Temporal(TemporalType.TIMESTAMP)
    private Date registrationDate;

    @JsonIgnore
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "client_subscription",
            joinColumns = @JoinColumn(name = "client_id"),
            inverseJoinColumns = @JoinColumn(name = "subscription_id")
    )
    private Set<SubscriptionModel> subscriptions = new HashSet<>();

    public ClientModel() {
        this.registrationDate = new Date();
    }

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

    public Set<SubscriptionModel> getSubscriptions() { return subscriptions; }
    public void setSubscriptions(Set<SubscriptionModel> subscriptions) { this.subscriptions = subscriptions; }

}