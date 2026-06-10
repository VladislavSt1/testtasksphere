package ru.t1.sphere.repository;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GitRepositoryRequest(
        @NotBlank @Size(max = 160) String name,
        @NotBlank @Size(max = 500) String url,
        @Size(max = 5000) String description,
        @NotBlank @Size(max = 80) String mainBranch
) {
}
