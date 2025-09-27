package n4d3sh1k4.expensCounter.dto.counterLog;

import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Data
public class LogEntry {
    private UUID id;
    private String description;
    private float amount;
    private Instant timestamp;
}