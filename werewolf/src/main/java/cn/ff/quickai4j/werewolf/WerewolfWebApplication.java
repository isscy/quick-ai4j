package cn.ff.quickai4j.werewolf;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;

import static cn.ff.quickai4j.werewolf.config.WerewolfGameConfig.LLM_KEY;

@SpringBootApplication(scanBasePackages = "cn.ff.quickai4j.werewolf")
public class WerewolfWebApplication {

    public static void main(String[] args) throws IOException {
        // Check API key
        String apiKey = System.getenv(LLM_KEY);
        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("Error: DASHSCOPE_API_KEY environment variable not set.");
            System.err.println("Please set it before starting the game.");
            System.exit(1);
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("          Werewolf Game - Web Interface");
        System.out.println("=".repeat(60));

        SpringApplication.run(WerewolfWebApplication.class, args);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("  Server started! Open http://localhost:8080 in your browser");
        System.out.println("=".repeat(60) + "\n");
    }







}