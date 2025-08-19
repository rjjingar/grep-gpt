package org.grepgpt.controller;

import org.grepgpt.models.ext.CommandRequest;
import org.grepgpt.models.ext.CommandResponse;
import org.grepgpt.service.RegExService;
import org.grepgpt.service.ShellService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grep-gpt")
public class CommandController {

    private final ShellService shellService;
    private final RegExService regExService;

    public CommandController(ShellService shellService, RegExService regExService) {
        this.shellService = shellService;
        this.regExService = regExService;
    }

    @PostMapping("/regexp/generate")
    public ResponseEntity<CommandResponse> generateRegEx(@RequestBody CommandRequest request) {
        CommandResponse response = regExService.buildRegEx(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/regexp/explain")
    public ResponseEntity<CommandResponse> explainRegEx(@RequestBody CommandRequest request) {
        CommandResponse response = regExService.explainRegEx(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/shell/generate")
    public ResponseEntity<CommandResponse> generateShell(@RequestBody CommandRequest request) {
        CommandResponse response = shellService.buildShell(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/shell/explain")
    public ResponseEntity<CommandResponse> explainShell(@RequestBody CommandRequest request) {
        CommandResponse response = shellService.explainShell(request);
        return ResponseEntity.ok(response);
    }
}
