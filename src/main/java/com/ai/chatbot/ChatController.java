package com.ai.chatbot;

import com.ai.chatbot.dto.ChatRequest;
import com.ai.chatbot.dto.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;
    private final ConversationStore store;

    @PostMapping
    public String chat(
            @RequestBody ChatRequest request
    ) {

        return chatService.ask(
                request.sessionId(),
                request.message()
        );
    }

    @GetMapping("/history/{sessionId}")
    public List<Message> getHistory(@PathVariable String sessionId){

        return store.getHistory(sessionId);
    }

    @DeleteMapping("history/{sessionId}")
    public String deleteHistory(@PathVariable String sessionId){
        store.deleteHistory(sessionId);
        return "Successfully Deleted";
    }
}
