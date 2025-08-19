package org.grepgpt.models.ext;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class CommandRequest {
    private String command;
    private String flavor;
    private List<String> flags;
    private List<String> optionalPositiveExamples;
    private List<String> optionalNegativeExamples;
    private List<String> optionalExamplesToTest;
}
