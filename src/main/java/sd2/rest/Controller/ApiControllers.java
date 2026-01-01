package sd2.rest.Controller;

import org.springframework.web.bind.annotation.*;
import sd2.rest.Models.Task;
import sd2.rest.Repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@RestController
public class ApiControllers {

    @Autowired
    private TaskRepo taskRepo;

    @GetMapping("/")
    public String getPage() {
        return "Welcome";
    }

    @GetMapping("/tasks")
    public List<Task> getTasks() {
        return taskRepo.findAll();
    }

    @PostMapping("/save")
    public String saveTask(@RequestBody Task task) {
        taskRepo.save(task);
        return "Saved...";
    }

    @PutMapping("update/{id}")
    public String updateTask(@PathVariable long id, @RequestBody Task task) {
        Task updatedTask = taskRepo.findById(id).get();
        updatedTask.setUsername(task.getUsername());
        updatedTask.setCompleted(task.getCompleted());
        updatedTask.setDescription(task.getDescription());
        taskRepo.save(updatedTask);
        return "Updated...";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable long id) {
        Task deleteTask = taskRepo.findById(id).get();
        taskRepo.delete(deleteTask);
        return "Deleted task with id: " + id;
    }
}
