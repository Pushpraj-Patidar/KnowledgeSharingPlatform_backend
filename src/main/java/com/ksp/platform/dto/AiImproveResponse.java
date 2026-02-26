package com.ksp.platform.dto;

import lombok.Data;
import java.util.List;

@Data
public class AiImproveResponse {
    private String improvedContent;
    private String suggestedTitle;
    private String summary;
    private List<String> suggestedTags;
}
