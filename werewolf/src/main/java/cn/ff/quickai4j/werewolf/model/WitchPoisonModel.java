package cn.ff.quickai4j.werewolf.model;


/**
 * Structured output model for witch's poison decision.
 */
public class WitchPoisonModel {
    public Boolean usePoisonPotion;
    public String targetPlayer;
    public String reason;

    public WitchPoisonModel() {}
}