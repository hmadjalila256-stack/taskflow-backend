
package TaskFlowAPI.controller;

import TaskFlowAPI.entity.Task;
import TaskFlowAPI.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // GET : récupérer toutes les tâches avec filtres
    @GetMapping
    public List<Task> getAllTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority) {

        return taskService.getTasks(status, priority);
    }

    // GET : récupérer une tâche par ID
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    // POST : ajouter une nouvelle tâche
    @PostMapping
    public Task createTask(@Valid @RequestBody Task task) {
        return taskService.createTask(task);
    }

    // PUT : modifier une tâche
    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable Long id,
            @Valid @RequestBody Task task) {

        return taskService.updateTask(id, task);
    }

    // PATCH : marquer une tâche comme terminée
    @PatchMapping("/{id}")
    public Task completeTask(@PathVariable Long id) {
        return taskService.markCompleted(id);
    }

    // DELETE : supprimer une tâche
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }
}
