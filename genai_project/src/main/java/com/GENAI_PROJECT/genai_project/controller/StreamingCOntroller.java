package com.GENAI_PROJECT.genai_project.controller;

import com.GENAI_PROJECT.genai_project.service.StreamingService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class StreamingCOntroller {

    private StreamingService streamingService;

    public StreamingCOntroller(StreamingService streamingService)
    {
        this.streamingService = streamingService;
    }

    @PostMapping("/stream")
    public Flux<String> createStream(@RequestBody String message)
    {
        return streamingService.createStream(message);
    }
}
