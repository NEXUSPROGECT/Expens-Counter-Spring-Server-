package n4d3sh1k4.expensCounter.controller.counter;

import n4d3sh1k4.expensCounter.dto.CounterDTO;
import n4d3sh1k4.expensCounter.mapper.CounterMapper;
import n4d3sh1k4.expensCounter.model.User;
import n4d3sh1k4.expensCounter.repository.UserRepository;
import n4d3sh1k4.expensCounter.service.CounterService;
import n4d3sh1k4.expensCounter.model.counter.Counter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api-v1/counters")
public class CounterController {

    @Autowired
    private CounterService counterService;

    @Autowired
    private CounterMapper counterMapper;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<CounterDTO>> getCounters(Principal principal) {
        List<Counter> counters = counterService.getCountersByUserId(userRepository.findByUsername(principal.getName()).getId());
        return ResponseEntity.ok(counterMapper.toDtos(counters));
    }

    @PostMapping("/update-all")
    public ResponseEntity<Void> updateCounters(@RequestBody List<CounterDTO> dtos, Principal principal) {
        List<Counter> counters = counterMapper.fromDtos(dtos, principal);
        counterService.saveCounters(counters);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/update")
    public ResponseEntity<Void> updateCounter(@RequestBody CounterDTO dto, Principal principal) {
        counterService.saveCounter(counterMapper.fromDto(dto), userRepository.findByUsername(principal.getName()));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create")
    public ResponseEntity<Void> createCounter(@RequestBody CounterDTO dto, Principal principal) {
        String username = principal.getName();
        User user = userRepository.findByUsername(username);
        Counter counter = counterMapper.fromDto(dto);
        counter.setUser(user);
        if(dto.getId() == null) {
            counter.setId(UUID.randomUUID());
        }
        counterService.createCounter(counter);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCounter(@PathVariable UUID id, Principal principal) {
        User user = userRepository.findByUsername(principal.getName());
        try {
            counterService.deleteCounter(id, user);
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Removal failed: " + e.getMessage());
        }
        return ResponseEntity.ok().build();
    }
}
