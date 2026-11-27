package com.practise.Sbapp02.ai;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class EnvironmentCheck implements CommandLineRunner {

    @Override
    public void run(String... args) {

        String key = System.getenv("OPENAI_API_KEY");

        if (key == null || key.isBlank()) {

            System.out.println("❌ GEMINI_API_KEY NOT FOUND");

        } else {

            System.out.println("✅ GEMINI_API_KEY FOUND");

            System.out.println(
                "Key starts with: "
                + key.substring(0, Math.min(7, key.length()))
                + "..."
            );
        }
    }
}