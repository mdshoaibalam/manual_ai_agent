package com.ai.chatbot.service;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class CalculatorTool implements AgentTool{
    @Override
    public String getName() {
        return "calculator";
    }

    @Override
    public String getDescription() {
        return """
                Perform arithmetic operations.
                Required arguments:
                a
                b
                operation
                """;
    }

    @Override
    public String execute(Map<String,String> args) {
        double a =
                Double.parseDouble(
                        args.get("a")
                );

        double b =
                Double.parseDouble(
                        args.get("b")
                );

        String operation =
                args.get("operation");

        return switch (operation) {

            case "add" -> String.valueOf(a + b);

            case "subtract" -> String.valueOf(a - b);

            case "multiply" -> String.valueOf(a * b);

            case "divide" -> String.valueOf(a / b);

            default -> "Unsupported operation";
        };

    }
}
