package n4d3sh1k4.expensCounter.repository;

import n4d3sh1k4.expensCounter.model.authority.Privilege;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PrivilegeRepository extends JpaRepository<Privilege, UUID> {
    Privilege findByName(String name);
}
