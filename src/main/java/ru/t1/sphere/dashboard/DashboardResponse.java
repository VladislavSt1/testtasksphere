package ru.t1.sphere.dashboard;

import java.util.Map;

public record DashboardResponse(
        long totalTasks,
        Map<String, Long> tasksByStatus,
        long knowledgeArticles,
        long gitRepositories
) {
}
