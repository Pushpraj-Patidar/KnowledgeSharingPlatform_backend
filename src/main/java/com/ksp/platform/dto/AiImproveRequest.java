package com.ksp.platform.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AiImproveRequest {
    @NotBlank(message = "Content is required for AI improvement")
    private String content;
}
