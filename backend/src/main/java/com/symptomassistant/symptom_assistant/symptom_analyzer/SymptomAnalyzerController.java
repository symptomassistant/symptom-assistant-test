package com.symptomassistant.symptom_assistant.symptom_analyzer;

import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.AnswerDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.QuestionDto;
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

    @PostMapping("/question")
    public AnswerDto askQuestion(@RequestBody() QuestionDto reqBody) {
        return new AnswerDto(this.symptomAnalyzerService.getAnswer(reqBody.question()));
    }
}
