package n4d3sh1k4.expensCounter.model.counter;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import n4d3sh1k4.expensCounter.model.User;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "counter_log")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CounterLog {
    @Id
    @Column(name = "id")
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "counter_id")
    private Counter counter;

    @Column(name = "change_amount")
    private float changeAmount;

    @Column(name = "changed_at_utc")
    private Instant changedAtUtc;

    @Column(name = "timezone")
    private String timezone;

    @Column(name = "description")
    private String description;
}