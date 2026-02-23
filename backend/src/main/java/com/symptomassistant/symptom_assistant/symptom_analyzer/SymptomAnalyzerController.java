package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.ResponseDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.MessageDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/symptom-analyzer")
public class SymptomAnalyzerController {
    private final SymptomAnalyzerService symptomAnalyzerService;

    public SymptomAnalyzerController(SymptomAnalyzerService service) {
        this.symptomAnalyzerService = service;
    }

    @PostMapping("")
    public ResponseEntity<?> sendMessage(@RequestBody() MessageDto reqBody) {
        try {
            ResponseDto res = this.symptomAnalyzerService.getResponse(reqBody.content());
            return ResponseEntity.ok(res);
        } catch (JsonProcessingException e) {
            ProblemDetail err = ProblemDetail.forStatus(HttpStatus.SERVICE_UNAVAILABLE);
            err.setTitle("Ollama service couldn't produce an answer");
            err.setDetail(e.getMessage());
            return ResponseEntity.status(err.getStatus()).body(err);
        }
    }
}
