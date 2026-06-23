package cn.ff.quickai4j.werewolf.helper.localization;


import cn.ff.quickai4j.werewolf.entity.GameState;
import cn.ff.quickai4j.werewolf.entity.Player;
import cn.ff.quickai4j.werewolf.entity.Role;
import io.agentscope.core.message.Msg;


/**
 * Interface for providing game prompts in different languages.
 *
 * <p>This interface defines all prompts that will be sent to agents during the game,
 * including system prompts for role initialization and various phase-specific prompts.
 */
public interface PromptProvider {

    String getSystemPrompt(Role role, String playerName);

    Msg createWerewolfDiscussionPrompt(GameState state);

    Msg createWerewolfVotingPrompt(GameState state);

    Msg createWitchHealPrompt(Player victim);

    Msg createWitchPoisonPrompt(GameState state, boolean usedHeal);

    Msg createSeerCheckPrompt(GameState state);

    Msg createSeerResultPrompt(Player target);

    String createNightResultAnnouncement(GameState state);

    Msg createDiscussionPrompt(GameState state, int round);

    Msg createVotingPrompt(GameState state);

    Msg createHunterShootPrompt(GameState state, Player hunter);
}