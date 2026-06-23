package cn.ff.quickai4j.werewolf.config;

public class WerewolfGameConfig {

    public static final String LLM_KEY = "DASH_SCOPE_API_KEY";
    public static final String LLM_MODEL = "qwen3.6-35b-a3b";

    // Role counts (total 9 players)
    public static final int VILLAGER_COUNT = 3;
    public static final int WEREWOLF_COUNT = 3;
    public static final int SEER_COUNT = 1;
    public static final int WITCH_COUNT = 1;
    public static final int HUNTER_COUNT = 1;

    // Game rules
    public static final int MAX_ROUNDS = 30;
    public static final int MAX_DISCUSSION_ROUNDS = 3;

    // Model configuration
    public static final String DEFAULT_MODEL = LLM_MODEL;

    private WerewolfGameConfig() {
        // Utility class
    }
}