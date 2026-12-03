package com.radom07.github_proxy.dto;

import lombok.Builder;

import java.time.Instant;

@Builder
public record GitHubRepositoryOut(
        String fullName,
        String description,
        String cloneUrl,
        int stars,
        Instant createdAt
) {
}
