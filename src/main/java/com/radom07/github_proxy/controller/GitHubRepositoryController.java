package com.radom07.github_proxy.controller;

import com.radom07.github_proxy.service.GitHubRepositoryService;
import com.radom07.github_proxy.dto.GitHubRepositoryOut;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/repositories")
@RequiredArgsConstructor
public class GitHubRepositoryController {

    private final GitHubRepositoryService gitHubRepositoryService;

    @GetMapping("/{owner}/{repository-name}")
    public GitHubRepositoryOut getRepository(@PathVariable("owner") String owner,
                                             @PathVariable("repository-name") String repositoryName) {
        return gitHubRepositoryService.getRepository(owner, repositoryName);
    }
}
