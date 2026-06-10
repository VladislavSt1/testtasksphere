package ru.t1.sphere.knowledge;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record KnowledgeArticleRequest(
        @NotBlank @Size(max = 220) String title,
        @NotBlank @Size(max = 20000) String content,
        @Size(max = 120) String category
) {
}
