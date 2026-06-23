package cn.ff.quickai4j.werewolf.helper.event;


/**
 * Event types for the Werewolf game web interface.
 */
public enum GameEventType {
    /** Game initialization with player info. */
    GAME_INIT,

    /** Phase change (night/day). */
    PHASE_CHANGE,

    /** Player speaks during discussion. */
    PLAYER_SPEAK,

    /** Player casts a vote. */
    PLAYER_VOTE,

    /** Special role action (witch/seer/hunter). */
    PLAYER_ACTION,

    /** Player is eliminated. */
    PLAYER_ELIMINATED,

    /** Player is resurrected (by witch). */
    PLAYER_RESURRECTED,

    /** Game statistics update. */
    STATS_UPDATE,

    /** System message/announcement. */
    SYSTEM_MESSAGE,

    /** Game ends with winner. */
    GAME_END,

    /** Error occurred. */
    ERROR
}