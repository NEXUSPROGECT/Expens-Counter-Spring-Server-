package n4d3sh1k4.expensCounter.dto.user.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterDTO {
    @NotBlank(message = "Имя не должно быть пустым")
    private String username;

    //@Size(min = 8, message = "Пароль должен содержать не менее 8 символов")
    private String password;

    //@Size(min = 8, message = "Пароль должен содержать не менее 8 символов")
    private String confirmPassword;
}
