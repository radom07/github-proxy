package com.radom07.github_proxy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record GitHubRepositoryIn(
        @JsonProperty("full_name") String fullName,
        @JsonProperty("description") String description,
        @JsonProperty("clone_url") String cloneUrl,
        @JsonProperty("stargazers_count") int stars,
        @JsonProperty("created_at") Instant createdAt
) {
}
