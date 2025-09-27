package n4d3sh1k4.expensCounter.dto.counterLog;

import lombok.Data;

import java.util.Map;

@Data
public class SummaryResponse {
    private Map<String, PeriodSummary> summary; // Ключ: дата в формате периода
    private String periodType;
}
