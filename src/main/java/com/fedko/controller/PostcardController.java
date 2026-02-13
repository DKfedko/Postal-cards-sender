package com.fedko.controller;

import com.fedko.service.PostcardWriterAi;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/postcard")
@RequiredArgsConstructor
public class PostcardController {

    private final PostcardWriterAi postcardWriterAi;

    @PostMapping("/rewrite")
    public String rewrite(@RequestBody String rawText) {
        return postcardWriterAi.rewriteMessage(rawText);
    }
}
