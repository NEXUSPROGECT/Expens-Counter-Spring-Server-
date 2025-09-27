package n4d3sh1k4.expensCounter.controller.user;

import n4d3sh1k4.expensCounter.dto.user.account.UserChangeDTO;
import n4d3sh1k4.expensCounter.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/u")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/get-account")
    public ResponseEntity<?> getUserInfo(Principal principal) {
        return ResponseEntity.ok().body(userService.getUserInfo(principal.getName()));
    }

    @PostMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody UserChangeDTO userChangeDTO, Principal principal) {
        if (userService.updateUser(principal.getName(), userChangeDTO) == null) {
            return ResponseEntity.status(401).body("Data error");
        }
        return ResponseEntity.ok().build();
    }
}
