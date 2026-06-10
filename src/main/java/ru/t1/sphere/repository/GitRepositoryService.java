package ru.t1.sphere.repository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

@Service
public class GitRepositoryService {
    private final GitRepositoryRepository repository;

    public GitRepositoryService(GitRepositoryRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<GitRepository> findAll(String query) {
        String normalizedQuery = query == null ? null : query.toLowerCase(Locale.ROOT).trim();
        return repository.findAll().stream()
                .filter(repo -> normalizedQuery == null || normalizedQuery.isBlank()
                        || contains(repo.getName(), normalizedQuery)
                        || contains(repo.getUrl(), normalizedQuery)
                        || contains(repo.getDescription(), normalizedQuery))
                .sorted(Comparator.comparing(GitRepository::getCreatedAt).reversed())
                .toList();
    }

    @Transactional(readOnly = true)
    public GitRepository findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Git repository not found: " + id));
    }

    @Transactional
    public GitRepository create(GitRepositoryRequest request) {
        GitRepository repo = new GitRepository();
        apply(request, repo);
        return repository.save(repo);
    }

    @Transactional
    public GitRepository update(Long id, GitRepositoryRequest request) {
        GitRepository repo = findById(id);
        apply(request, repo);
        return repository.save(repo);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

    private void apply(GitRepositoryRequest request, GitRepository repo) {
        repo.setName(request.name());
        repo.setUrl(request.url());
        repo.setDescription(request.description());
        repo.setMainBranch(request.mainBranch());
    }

    private boolean contains(String source, String query) {
        return source != null && source.toLowerCase(Locale.ROOT).contains(query);
    }
}
