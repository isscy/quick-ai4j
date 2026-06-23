package cn.ff.quickai4j.werewolf.helper.localization;


import cn.ff.quickai4j.werewolf.entity.Role;

/**
 * Interface for providing UI messages in different languages.
 *
 * <p>This interface defines all user-facing messages displayed during the game,
 * including titles, status messages, and announcements.
 */
public interface GameMessages {

    String getWelcomeTitle();

    String getWelcomeDescription();

    String getRoleSymbol(Role role);

    String getRoleDisplayName(Role role);

    String getPlayerAssignments();

    String getInitializingGame();

    String getNightPhaseTitle();

    String getDayPhaseTitle();

    String getVotingPhaseTitle();

    String getNightPhaseComplete();

    String getWerewolvesDiscussion();

    String getWerewolfDiscussionRound(int round);

    String getWerewolfVoting();

    String getWerewolvesChose(String name);

    String getWitchActions();

    String getWitchSeesVictim(String name);

    String getWitchHealDecision(String name, String decision, String reason);

    String getWitchUsedHeal(String name);

    String getWitchPoisonDecision(String name, String decision, String target, String reason);

    String getWitchUsedPoison(String name);

    String getSeerCheck();

    String getSeerCheckDecision(String seerName, String targetName, String reason);

    String getSeerCheckResult(String name, String identity);

    String getDayDiscussion();

    String getDiscussionRound(int round);

    String getVotingResults();

    String getNoValidVotes();

    String getTieMessage(String players, String selected);

    String getVoteCount(String name, int votes);

    String getPlayerEliminated(String name, String role);

    String getHunterShoot();

    String getHunterShootDecision(
            String hunterName, String decision, String targetName, String reason);

    String getHunterShotPlayer(String targetName, String role);

    String getHunterNoShoot();

    String getGameOver();

    String getVillagersWin();

    String getVillagersWinExplanation();

    String getWerewolvesWin();

    String getWerewolvesWinExplanation();

    String getMaxRoundsReached();

    String getFinalStatus();

    String getAlivePlayers();

    String getAllPlayersAndRoles();

    String getGameStatus(int round);

    String getAliveStatus(int alive, int werewolves, int villagers);

    String getStatusLabel(boolean isAlive);

    String getVoteParsingError(String name);

    String getErrorInDecision(String context);

    String getIsWerewolf();

    String getNotWerewolf();

    String getDecisionYes();

    String getDecisionNo();

    String getWitchHealYes();

    String getWitchPoisonYes();

    String getHunterShootYes();

    String getHunterShootNo();

    String getVoteDetail(String voterName, String targetName, String reason);

    String getSystemWerewolfKillResult(String playerName);

    String getSystemVotingResult(String playerName);

    String getSystemWerewolfDiscussing();

    String getSystemWitchActing();

    String getSystemWitchSeesVictim(String playerName);

    String getSystemSeerActing();

    String getSystemDayDiscussionStart();

    String getSystemVotingStart();

    String getSystemHunterSkill();

    String getActionWitchUseHeal();

    String getActionWitchHealResult();

    String getActionWitchHealSkip();

    String getActionWitchUsePoison();

    String getActionWitchPoisonResult();

    String getActionWitchPoisonSkip();

    String getActionSeerCheck();

    String getActionHunterShoot();

    String getActionHunterShootResult();

    String getActionHunterShootSkip();

    String getErrorWitchHeal(String error);

    String getErrorWitchPoison(String error);

    String getErrorSeerCheck(String error);

    String getErrorHunterShoot(String error);
}