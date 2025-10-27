package com.ed.your_safety_24.dto.user;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserRegistrationDto {

    @NotBlank(message = "Будь ласка, введіть вашу електронну пошту")
    @Email(message = "Електронна пошта має бути у форматі example@domain.com")
    private String email;

    @NotBlank(message = "Пароль не може бути порожнім")
    @Size(min = 8, message = "Пароль має містити щонайменше 8 символів")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]+$",
            message = "Пароль повинен містити великі літери, малі літери та цифри"
    )
    private String password;

    @NotBlank(message = "Пароль не може бути порожнім")
    @Size(min = 8, message = "Пароль має містити щонайменше 8 символів")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]+$",
            message = "Пароль повинен містити великі літери, малі літери та цифри"
    )
    private String confirmPassword;

    @NotBlank(message = "Будь ласка, введіть ваше ім'я")
    @Size(max = 50, message = "Ім'я не може перевищувати 50 символів")
    private String firstName;

    @NotBlank(message = "Будь ласка, введіть ваше прізвище")
    @Size(max = 50, message = "Прізвище не може перевищувати 50 символів")
    private String lastName;
}