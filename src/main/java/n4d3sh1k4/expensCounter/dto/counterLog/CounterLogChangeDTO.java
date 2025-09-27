package n4d3sh1k4.expensCounter.dto.counterLog;

import java.time.Instant;
import java.util.UUID;
import lombok.Data;

@Data
public class CounterLogChangeDTO {
    private UUID id;
    private UUID counter;
    private float changeAmount;
    private Instant changedAtUtc;
    private String timezone;
    private String description;
}
