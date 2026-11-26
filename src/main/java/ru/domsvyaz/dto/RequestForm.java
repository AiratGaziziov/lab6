package ru.domsvyaz.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RequestForm {
    @NotBlank(message = "Укажите имя жителя")
    @Size(max = 80, message = "Имя должно быть не длиннее 80 символов")
    private String residentName;

    @NotBlank(message = "Укажите адрес")
    @Size(max = 120, message = "Адрес должен быть не длиннее 120 символов")
    private String address;

    @NotBlank(message = "Выберите категорию")
    private String category;

    @NotBlank(message = "Опишите проблему")
    @Size(min = 10, max = 1500, message = "Описание должно содержать от 10 до 1500 символов")
    private String description;

    public String getResidentName() { return residentName; }
    public void setResidentName(String residentName) { this.residentName = residentName; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
