package n4d3sh1k4.expensCounter.dto.counterLog;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class PeriodSummary {
    private float totalExpense;
    private float totalIncome;
    private int transactionCount;
    private List<LogEntry> topExpenses;
}
