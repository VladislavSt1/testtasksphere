package ru.t1.sphere.dashboard;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.t1.sphere.knowledge.KnowledgeArticleRepository;
import ru.t1.sphere.repository.GitRepositoryRepository;
import ru.t1.sphere.task.TaskRepository;
import ru.t1.sphere.task.TaskStatus;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class DashboardService {
    private final TaskRepository taskRepository;
    private final KnowledgeArticleRepository knowledgeArticleRepository;
    private final GitRepositoryRepository gitRepositoryRepository;

    public DashboardService(TaskRepository taskRepository,
                            KnowledgeArticleRepository knowledgeArticleRepository,
                            GitRepositoryRepository gitRepositoryRepository) {
        this.taskRepository = taskRepository;
        this.knowledgeArticleRepository = knowledgeArticleRepository;
        this.gitRepositoryRepository = gitRepositoryRepository;
    }

    @Transactional(readOnly = true)
    public DashboardResponse getDashboard() {
        Map<String, Long> byStatus = new LinkedHashMap<>();
        Arrays.stream(TaskStatus.values())
                .forEach(status -> byStatus.put(status.name(), taskRepository.countByStatus(status)));

        return new DashboardResponse(
                taskRepository.count(),
                byStatus,
                knowledgeArticleRepository.count(),
                gitRepositoryRepository.count()
        );
    }
}
