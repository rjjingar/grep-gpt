package org.grepgpt.models.ext;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class CommandExplainRequest {
    private String command;
    private String flavor;
    private List<String> flags;
    private List<String> optionalExamplesToTest;
}
