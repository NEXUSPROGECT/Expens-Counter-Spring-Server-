package n4d3sh1k4.expensCounter.repository;

import n4d3sh1k4.expensCounter.model.authority.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RoleRepository extends JpaRepository<Role, UUID> {
    Role findByName(String name);
}
