package n4d3sh1k4.expensCounter.controller.user;

import jakarta.validation.Valid;
import n4d3sh1k4.expensCounter.security.jwt.JwtResponse;
import n4d3sh1k4.expensCounter.security.jwt.JwtUtil;
import n4d3sh1k4.expensCounter.dto.user.auth.LoginDTO;
import n4d3sh1k4.expensCounter.dto.user.auth.RegisterDTO;
import n4d3sh1k4.expensCounter.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class UserAuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;

    private AuthenticationManager authenticationManager;

    public UserAuthController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    //Регистрация пользователя
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterDTO registerDto) {
        if (userService.registerNewUser(registerDto) == null) {
            return ResponseEntity.status(401).body("User already exists");
        }
        return ResponseEntity.ok().build();
    }

    //Авторизация пользователя
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody LoginDTO loginDto) {
        try {
            UsernamePasswordAuthenticationToken authenticationToken =
                    new UsernamePasswordAuthenticationToken(loginDto.getUsername(), loginDto.getPassword());

            Authentication authentication = authenticationManager.authenticate(authenticationToken);

            String token = jwtUtil.generateToken(loginDto.getUsername());
            return ResponseEntity.ok(new JwtResponse(token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body("Authentication failed: " + e.getMessage());
        }
    }

    //Валидация токена авторизации пользователя
    @GetMapping("/validate")
    public ResponseEntity<?> validateToken() {
        return ResponseEntity.ok().build();
    }
}
