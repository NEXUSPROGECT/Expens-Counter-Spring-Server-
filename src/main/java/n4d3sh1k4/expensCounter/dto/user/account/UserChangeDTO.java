package n4d3sh1k4.expensCounter.dto.user.account;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserChangeDTO {
    String username;
    String oldPassword;
    String newPassword;
}
