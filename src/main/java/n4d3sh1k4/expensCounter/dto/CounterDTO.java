package n4d3sh1k4.expensCounter.dto;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.Data;

@Data
public class CounterDTO {
    private String name;
    private float value;
    private UUID id;
}