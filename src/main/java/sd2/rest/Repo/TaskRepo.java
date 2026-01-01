package sd2.rest.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import sd2.rest.Models.Task;

public interface TaskRepo extends JpaRepository<Task,Long> {
}
