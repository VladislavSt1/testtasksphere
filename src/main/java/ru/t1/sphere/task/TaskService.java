package ru.t1.sphere.task;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<Task> findAll(TaskStatus status, String query) {
        String normalizedQuery = query == null ? null : query.toLowerCase(Locale.ROOT).trim();
        return taskRepository.findAll().stream()
                .filter(task -> status == null || task.getStatus() == status)
                .filter(task -> normalizedQuery == null || normalizedQuery.isBlank()
                        || contains(task.getTitle(), normalizedQuery)
                        || contains(task.getDescription(), normalizedQuery)
                        || contains(task.getAssignee(), normalizedQuery))
                .sorted(Comparator.comparing(Task::getCreatedAt).reversed())
                .toList();
    }

    @Transactional(readOnly = true)
    public Task findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task not found: " + id));
    }

    @Transactional
    public Task create(TaskRequest request) {
        Task task = new Task();
        apply(request, task);
        return taskRepository.save(task);
    }

    @Transactional
    public Task update(Long id, TaskRequest request) {
        Task task = findById(id);
        apply(request, task);
        return taskRepository.save(task);
    }

    @Transactional
    public void delete(Long id) {
        Task task = findById(id);
        taskRepository.delete(task);
    }

    private void apply(TaskRequest request, Task task) {
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setStatus(request.status());
        task.setPriority(request.priority());
        task.setAssignee(request.assignee());
        task.setDueDate(request.dueDate());
    }

    private boolean contains(String source, String query) {
        return source != null && source.toLowerCase(Locale.ROOT).contains(query);
    }
}
