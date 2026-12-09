package org.springollama.springaiollama.controller;

import org.springollama.springaiollama.service.SummaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/summary")
public class SummaryController {

    private final SummaryService summaryService;

    public SummaryController(SummaryService summaryService) {
        this.summaryService = summaryService;
    }

    @PostMapping
    public ResponseEntity<String> summarize(@RequestBody(required = false) String text) {
        if (text == null || text.isBlank()) {
            return ResponseEntity.badRequest().body("Text to summarize must not be empty.");
        }

        String summary = summaryService.summarize(text);
        return ResponseEntity.ok(summary);
    }
}
