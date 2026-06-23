package cn.ff.quickai4j.werewolf.entity;


import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represents the current state of the Werewolf game.
 */
public class GameState {
    private final List<Player> allPlayers;
    private final Player seer;
    private final Player witch;
    private final Player hunter;

    private int currentRound;
    private Player lastNightVictim;
    private Player lastPoisonedVictim;
    private boolean lastVictimResurrected;

    public GameState(List<Player> allPlayers) {
        this.allPlayers = new ArrayList<>(allPlayers);
        this.currentRound = 0;

        // Find special role players
        this.seer = findPlayerByRole(Role.SEER);
        this.witch = findPlayerByRole(Role.WITCH);
        this.hunter = findPlayerByRole(Role.HUNTER);
    }

    private Player findPlayerByRole(Role role) {
        return allPlayers.stream().filter(p -> p.getRole() == role).findFirst().orElse(null);
    }

    // Getters
    public List<Player> getAllPlayers() {
        return new ArrayList<>(allPlayers);
    }

    public List<Player> getAlivePlayers() {
        return allPlayers.stream().filter(Player::isAlive).collect(Collectors.toList());
    }

    public List<Player> getAliveWerewolves() {
        return getAlivePlayers().stream()
                .filter(p -> p.getRole() == Role.WEREWOLF)
                .collect(Collectors.toList());
    }

    public List<Player> getAliveVillagers() {
        return getAlivePlayers().stream()
                .filter(p -> p.getRole().isVillagerCamp())
                .collect(Collectors.toList());
    }

    public Player getSeer() {
        return seer;
    }

    public Player getWitch() {
        return witch;
    }

    public Player getHunter() {
        return hunter;
    }

    public int getCurrentRound() {
        return currentRound;
    }

    public Player getLastNightVictim() {
        return lastNightVictim;
    }

    public Player getLastPoisonedVictim() {
        return lastPoisonedVictim;
    }

    public boolean isLastVictimResurrected() {
        return lastVictimResurrected;
    }

    // State modifiers
    public void nextRound() {
        this.currentRound++;
    }

    public void setLastNightVictim(Player victim) {
        this.lastNightVictim = victim;
    }

    public void setLastPoisonedVictim(Player victim) {
        this.lastPoisonedVictim = victim;
    }

    public void setLastVictimResurrected(boolean resurrected) {
        this.lastVictimResurrected = resurrected;
    }

    public void clearNightResults() {
        this.lastNightVictim = null;
        this.lastPoisonedVictim = null;
        this.lastVictimResurrected = false;
    }

    // Winning condition checks
    public boolean checkWerewolvesWin() {
        int aliveWerewolves = getAliveWerewolves().size();
        int aliveVillagers = getAliveVillagers().size();
        return aliveWerewolves > 0 && aliveWerewolves >= aliveVillagers;
    }

    public boolean checkVillagersWin() {
        return getAliveWerewolves().isEmpty();
    }

    public Player findPlayerByName(String name) {
        return allPlayers.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}