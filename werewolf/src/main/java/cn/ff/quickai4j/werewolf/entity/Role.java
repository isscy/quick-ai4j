package cn.ff.quickai4j.werewolf.entity;


/**
 * Represents different roles in the Werewolf game.
 */
public enum Role {
    VILLAGER("Villager", "villager"),
    WEREWOLF("Werewolf", "werewolf"),
    SEER("Seer", "seer"),
    WITCH("Witch", "witch"),
    HUNTER("Hunter", "hunter");

    private final String displayName;
    private final String camp; // "villager" or "werewolf"

    Role(String displayName, String camp) {
        this.displayName = displayName;
        this.camp = camp;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getCamp() {
        return camp;
    }

    public boolean isWerewolf() {
        return this == WEREWOLF;
    }

    public boolean isVillagerCamp() {
        return !isWerewolf();
    }
}