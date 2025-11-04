package Schedule.example.alert.repository;




import Schedule.example.alert.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repository extends JpaRepository<User, Long> {
}

