package ru.t1.sphere.repository;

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
@RequestMapping("/api/repositories")
@SecurityRequirement(name = "bearerAuth")
public class GitRepositoryController {
    private final GitRepositoryService service;

    public GitRepositoryController(GitRepositoryService service) {
        this.service = service;
    }

    @Operation(summary = "Получить список Git-репозиториев")
    @GetMapping
    public List<GitRepository> findAll(@RequestParam(required = false) String q) {
        return service.findAll(q);
    }

    @Operation(summary = "Получить Git-репозиторий по ID")
    @GetMapping("/{id}")
    public GitRepository findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Добавить Git-репозиторий")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GitRepository create(@Valid @RequestBody GitRepositoryRequest request) {
        return service.create(request);
    }

    @Operation(summary = "Обновить Git-репозиторий")
    @PutMapping("/{id}")
    public GitRepository update(@PathVariable Long id, @Valid @RequestBody GitRepositoryRequest request) {
        return service.update(id, request);
    }

    @Operation(summary = "Удалить Git-репозиторий")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
