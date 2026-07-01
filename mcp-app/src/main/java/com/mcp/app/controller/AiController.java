package com.mcp.app.controller;

import org.jspecify.annotations.Nullable;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiController {

    private final ChatClient chatClient;
    //Creating the external tools configuration for
    private final ToolCallbackProvider toolCallbackProvider;


    public AiController(ChatClient.Builder chatclientBuilder, ToolCallbackProvider toolCallbackProvider){

        this.chatClient =chatclientBuilder.
                defaultAdvisors(new SimpleLoggerAdvisor()).build();
        this.toolCallbackProvider= toolCallbackProvider;
    }

    @PostMapping("/chat")
    public @Nullable String getAiResult(){

        return chatClient.prompt()
                .user("""
                    Create a file named HelloWorld.java.
                    Write a Java Hello World program into that file.
                    Use the available filesystem tool instead of returning the code in the chat.
                    """)
                .tools(toolCallbackProvider)
                .call()
                .content();


    }

}
