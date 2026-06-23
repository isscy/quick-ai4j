package cn.ff.quickai4j.werewolf.model;


/**
 * Structured output model for hunter's shoot decision.
 */
public class HunterShootModel {
    public Boolean willShoot;
    public String targetPlayer;
    public String reason;

    public HunterShootModel() {}
}