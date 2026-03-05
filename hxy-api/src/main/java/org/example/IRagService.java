package org.example;

import org.example.response.Response;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

/**
 * @program: RAG
 * @description:
 * @author: hxy
 * @create: 2025-04-13 19:35
 **/

public interface IRagService {
    Response<List<String>> queryRagList();

    Response<String> upload(String ragTag, List<MultipartFile> files);

    Response<String> analyzeGitRepository(String repoUrl,String username,String token) throws Exception;

}
