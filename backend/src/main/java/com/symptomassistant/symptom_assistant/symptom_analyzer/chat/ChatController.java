package com.symptomassistant.symptom_assistant.symptom_analyzer.chat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.symptomassistant.symptom_assistant.auth.user.UserDetailsImpl;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.AssistantMessageDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.ChatDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.CreateChatResponseDto;
import com.symptomassistant.symptom_assistant.symptom_analyzer.dto.UserMessageDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("")
    public CreateChatResponseDto create(
            @AuthenticationPrincipal Jwt jwt
    ) {
        Long userId = Long.valueOf(jwt.getSubject());
        return new CreateChatResponseDto(this.chatService.create(userId));
    }

    @PostMapping("/{chatId}")
    public ResponseEntity<?> processMessage(
            @PathVariable Long chatId,
            @RequestBody() UserMessageDto reqBody
    ) {
        try {
            AssistantMessageDto res = this.chatService.processMessage(
                    chatId,
                    reqBody.content()
            );
            return ResponseEntity.ok(res);
        } catch (JsonProcessingException e) {
            ProblemDetail err = ProblemDetail.forStatus(HttpStatus.SERVICE_UNAVAILABLE);
            err.setTitle("Ollama service couldn't produce an answer");
            err.setDetail(e.getMessage());
            return ResponseEntity.status(err.getStatus()).body(err);
        }
    }

    @GetMapping("/{chatId}")
    public ChatDto getMessages(@PathVariable Long chatId) {
        return new ChatDto(this.chatService.getMessages(chatId));
    }
}
