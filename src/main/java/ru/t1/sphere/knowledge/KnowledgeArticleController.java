package ru.t1.sphere.knowledge;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
@SecurityRequirement(name = "bearerAuth")
public class KnowledgeArticleController {
    private final KnowledgeArticleService service;

    public KnowledgeArticleController(KnowledgeArticleService service) {
        this.service = service;
    }

    @Operation(summary = "Получить список статей базы знаний")
    @GetMapping
    public List<KnowledgeArticle> findAll(@RequestParam(required = false) String q) {
        return service.findAll(q);
    }

    @Operation(summary = "Получить статью по ID")
    @GetMapping("/{id}")
    public KnowledgeArticle findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Создать статью")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public KnowledgeArticle create(@Valid @RequestBody KnowledgeArticleRequest request) {
        return service.create(request);
    }

    @Operation(summary = "Обновить статью")
    @PutMapping("/{id}")
    public KnowledgeArticle update(@PathVariable Long id, @Valid @RequestBody KnowledgeArticleRequest request) {
        return service.update(id, request);
    }

    @Operation(summary = "Удалить статью")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
