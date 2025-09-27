package n4d3sh1k4.expensCounter.controller.apiState;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api-v1")
public class ApiStateController {

    @GetMapping("/health")
    public ResponseEntity<?> healthCheck(Principal principal) {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/versoin")
    public ResponseEntity<?> versionCheck(Principal principal) {
        return ResponseEntity.ok("api-v1");
    }
}
