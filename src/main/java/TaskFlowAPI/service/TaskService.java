
package TaskFlowAPI.service;

import TaskFlowAPI.entity.Task;
import TaskFlowAPI.repository.TaskRepository;
import TaskFlowAPI.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // GET ALL
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // GET WITH FILTERS
    public List<Task> getTasks(String status, String priority) {

        if (status != null && priority != null) {
            return taskRepository.findByStatusAndPriority(
                    status.toUpperCase(),
                    priority.toUpperCase()
            );
        }

        if (status != null) {
            return taskRepository.findByStatus(
                    status.toUpperCase()
            );
        }

        if (priority != null) {
            return taskRepository.findByPriority(
                    priority.toUpperCase()
            );
        }

        return taskRepository.findAll();
    }

    // GET BY ID
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Task not found with id: " + id
                    )
                );
    }

    // CREATE
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // UPDATE
    public Task updateTask(Long id, Task updatedTask) {

        Task task = getTaskById(id);

        task.setTitle(updatedTask.getTitle());
        task.setDescription(updatedTask.getDescription());
        task.setPriority(updatedTask.getPriority());
        task.setStatus(updatedTask.getStatus());
        task.setDueDate(updatedTask.getDueDate());

        return taskRepository.save(task);
    }

    // PATCH : MARK TASK AS COMPLETED
    public Task markCompleted(Long id) {

        Task task = getTaskById(id);

        task.setStatus("COMPLETED");

        return taskRepository.save(task);
    }

    // DELETE
    public void deleteTask(Long id) {

        Task task = getTaskById(id);

        taskRepository.delete(task);
    }
}
