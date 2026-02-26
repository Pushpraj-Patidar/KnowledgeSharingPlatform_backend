package com.ksp.platform.controller;

import com.ksp.platform.dto.AiImproveRequest;
import com.ksp.platform.service.AiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/improve")
    public ResponseEntity<?> improveContent(@Valid @RequestBody AiImproveRequest request) {
        return ResponseEntity.ok(aiService.improveContent(request.getContent()));
    }
}
