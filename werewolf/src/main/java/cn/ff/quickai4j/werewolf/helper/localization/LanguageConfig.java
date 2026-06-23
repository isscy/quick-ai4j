package cn.ff.quickai4j.werewolf.helper.localization;


import java.util.List;

/**
 * Interface for language-specific configuration.
 *
 * <p>This interface defines language-dependent configuration such as player names.
 */
public interface LanguageConfig {

    /**
     * Get the list of player names for this language.
     *
     * <p>Must contain at least 9 names for the 9 players in the game.
     *
     * @return List of player names
     */
    List<String> getPlayerNames();
}
