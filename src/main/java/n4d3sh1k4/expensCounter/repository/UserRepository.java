package n4d3sh1k4.expensCounter.repository;

import n4d3sh1k4.expensCounter.model.counter.Counter;
import n4d3sh1k4.expensCounter.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
    User findByCounters(List<Counter> counters);
    User findByUsername(String username);
}
