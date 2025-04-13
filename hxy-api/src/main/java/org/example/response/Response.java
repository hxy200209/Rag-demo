package org.example.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @program: RAG
 * @description:
 * @author: hxy
 * @create: 2025-04-13 19:36
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Response<T> implements Serializable {
    private String code;
    private String info;
    private T data;

}
