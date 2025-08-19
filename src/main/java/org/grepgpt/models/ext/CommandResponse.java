package org.grepgpt.models.ext;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class CommandResponse {
    private String command;
    private String flavor;
    private List<String> flags;
    private String explanation;
    private List<String> optionalPositiveExamples;
    private List<String> optionalNegativeExamples;

}
