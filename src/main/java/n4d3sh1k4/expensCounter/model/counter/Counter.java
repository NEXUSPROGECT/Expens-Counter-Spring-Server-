package n4d3sh1k4.expensCounter.model.counter;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import n4d3sh1k4.expensCounter.model.User;

import java.util.UUID;

@Entity
@Table(name = "counters")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Counter {
    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "name")
    private String name;

    @Column(name = "value")
    private float value;
    @Lob
    @Column(name = "image", columnDefinition = "LONGBLOB")
    @Basic(fetch = FetchType.LAZY)
    private byte[] image;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;
}