package org.example;

import org.springframework.ai.chat.ChatResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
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


    Flux<ChatResponse> generateStreamRag(String model, String ragTag, String message);
}
