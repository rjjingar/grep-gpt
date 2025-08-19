package org.grepgpt.models.ext;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Builder
@Getter
public class CommandExplainResponse {
    private String command;
    private String flavor;
    private String explanation;
}
