package com.radom07.github_proxy.feign;

import com.radom07.github_proxy.dto.GitHubRepositoryIn;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "github", url = "https://api.github.com")
public interface GitHubClient {

    @GetMapping(value = "/repos/{owner}/{repo}")
    GitHubRepositoryIn getRepository(@PathVariable("owner") String owner, @PathVariable("repo") String repo);
}
