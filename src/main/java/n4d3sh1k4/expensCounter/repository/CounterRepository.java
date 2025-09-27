package n4d3sh1k4.expensCounter.repository;

import n4d3sh1k4.expensCounter.model.counter.Counter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CounterRepository extends JpaRepository<Counter, UUID> {
    List<Counter> findByUserId(UUID userId);
}
