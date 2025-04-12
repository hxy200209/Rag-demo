package org.example;

import org.springframework.ai.chat.ChatResponse;
import reactor.core.publisher.Flux;

/**
 * @program: hxy-RAG
 * @description:
 * @author: hxy
 * @create: 2025-04-12 14:21
 **/

public interface IAiService {

    ChatResponse generate(String model,String message);
    Flux<ChatResponse>  generateStream(String model, String message);
}
