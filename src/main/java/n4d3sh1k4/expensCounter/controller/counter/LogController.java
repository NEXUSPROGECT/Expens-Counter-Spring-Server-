package n4d3sh1k4.expensCounter.controller.counter;

import n4d3sh1k4.expensCounter.dto.counterLog.CounterLogChangeDTO;
import n4d3sh1k4.expensCounter.dto.counterLog.SummaryPeriod;
import n4d3sh1k4.expensCounter.mapper.CounterLogMapper;
import n4d3sh1k4.expensCounter.model.counter.CounterLog;
import n4d3sh1k4.expensCounter.repository.CounterRepository;
import n4d3sh1k4.expensCounter.repository.UserRepository;
import n4d3sh1k4.expensCounter.service.CounterLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api-v1/counters/log")
public class LogController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CounterLogService counterLogService;

    @Autowired
    private CounterRepository counterRepository;

    @Autowired
    private CounterLogMapper counterLogMapper;

    @PostMapping("/update-all")
    public ResponseEntity<CounterLog> saveLogs(@RequestBody List<CounterLogChangeDTO> dtos, Principal principal) {
        List<CounterLog> logs = counterLogMapper.fromDtos(dtos, principal);
        counterLogService.saveLogs(logs, userRepository.findByUsername(principal.getName()));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/update")
    public ResponseEntity<CounterLog> updateLog(@RequestBody CounterLogChangeDTO dto, Principal principal) {
        CounterLog log = counterLogMapper.fromDto(dto);
        log.setUser(userRepository.findByUsername(principal.getName()));
        counterLogService.saveLog(log, userRepository.findByUsername(principal.getName()));
        return ResponseEntity.ok().build();
    }

    @PostMapping("/create")
    public ResponseEntity<Void> createLog(@RequestBody CounterLogChangeDTO dto, Principal principal) {
        CounterLog log = counterLogMapper.fromDto(dto);
        if (log.getId() == null) {
            log.setId(UUID.randomUUID());
        }
        log.setUser(userRepository.findByUsername(principal.getName()));
        log.setCounter(counterRepository.findById(dto.getCounter()).orElse(null));
        counterLogService.createLog(log);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{counterId}")
    public ResponseEntity<List<CounterLogChangeDTO>> getLogs(@PathVariable UUID counterId) {
        List<CounterLog> logs = counterLogService.getLogsByCounterId(counterId);
        List<CounterLogChangeDTO> dtos = counterLogMapper.toDtos(logs);
        return ResponseEntity.ok(dtos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLog(@PathVariable UUID id, Principal principal) {
        try {
            counterLogService.deleteLog(id, userRepository.findByUsername(principal.getName()));
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Removal failed: " + e.getMessage());
        }
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{counterId}/period-logs")
    public ResponseEntity<List<CounterLogChangeDTO>> getLogsForPeriod(
            @PathVariable UUID counterId,
            @RequestParam SummaryPeriod period,
            @RequestHeader("X-Timezone") String tz) {
        return ResponseEntity.ok(counterLogService.getLogsForPeriod(counterId, period, tz));
    }
}