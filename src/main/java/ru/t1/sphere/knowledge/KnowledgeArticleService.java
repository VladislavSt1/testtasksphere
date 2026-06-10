package ru.t1.sphere.knowledge;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;

@Service
public class KnowledgeArticleService {
    private final KnowledgeArticleRepository repository;

    public KnowledgeArticleService(KnowledgeArticleRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<KnowledgeArticle> findAll(String query) {
        String normalizedQuery = query == null ? null : query.toLowerCase(Locale.ROOT).trim();
        return repository.findAll().stream()
                .filter(article -> normalizedQuery == null || normalizedQuery.isBlank()
                        || contains(article.getTitle(), normalizedQuery)
                        || contains(article.getContent(), normalizedQuery)
                        || contains(article.getCategory(), normalizedQuery))
                .sorted(Comparator.comparing(KnowledgeArticle::getCreatedAt).reversed())
                .toList();
    }

    @Transactional(readOnly = true)
    public KnowledgeArticle findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Knowledge article not found: " + id));
    }

    @Transactional
    public KnowledgeArticle create(KnowledgeArticleRequest request) {
        KnowledgeArticle article = new KnowledgeArticle();
        apply(request, article);
        return repository.save(article);
    }

    @Transactional
    public KnowledgeArticle update(Long id, KnowledgeArticleRequest request) {
        KnowledgeArticle article = findById(id);
        apply(request, article);
        return repository.save(article);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(findById(id));
    }

    private void apply(KnowledgeArticleRequest request, KnowledgeArticle article) {
        article.setTitle(request.title());
        article.setContent(request.content());
        article.setCategory(request.category());
    }

    private boolean contains(String source, String query) {
        return source != null && source.toLowerCase(Locale.ROOT).contains(query);
    }
}
