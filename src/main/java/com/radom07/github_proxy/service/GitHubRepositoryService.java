package com.radom07.github_proxy.service;

import com.radom07.github_proxy.feign.GitHubClient;
import com.radom07.github_proxy.dto.GitHubRepositoryIn;
import com.radom07.github_proxy.dto.GitHubRepositoryOut;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GitHubRepositoryService {

    private final GitHubClient gitHubClient;

    public GitHubRepositoryOut getRepository(String owner, String repo) {
        GitHubRepositoryIn repository = gitHubClient.getRepository(owner, repo);
        return GitHubRepositoryOut.builder()
                .fullName(repository.fullName())
                .description(repository.description())
                .cloneUrl(repository.cloneUrl())
                .stars(repository.stars())
                .createdAt(repository.createdAt())
                .build();
    }
}
