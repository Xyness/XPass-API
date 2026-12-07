package fr.xyness.XPass.API;

import java.util.UUID;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Called once a player has finished a mission and its XP is written.
 *
 * <p>Asynchronous: it is called off the server threads, once the database has the change, and
 * the player may have left meanwhile, which is why it carries their UUID and name rather than a
 * {@code Player}.</p>
 */
public class PassMissionCompleteEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final String playerName;
    private final String season;
    private final String mission;
    private final long xp;

    /**
     * @param playerId   The player's UUID.
     * @param playerName The player's name.
     * @param season     The season's id.
     * @param mission The mission's id in its season file.
     * @param xp The pass XP it gave, bonuses included.
     */
    public PassMissionCompleteEvent(UUID playerId, String playerName, String season, String mission, long xp) {
        super(true);
        this.playerId = playerId;
        this.playerName = playerName;
        this.season = season;
        this.mission = mission;
        this.xp = xp;
    }

    /** @return The player's UUID. */
    public UUID getPlayerId() {
        return playerId;
    }

    /** @return The player's name. */
    public String getPlayerName() {
        return playerName;
    }

    /** @return The season's id. */
    public String getSeason() {
        return season;
    }

    /** @return The mission's id in its season file. */
    public String getMission() {
        return mission;
    }

    /** @return The pass XP it gave, bonuses included. */
    public long getXp() {
        return xp;
    }

    @Override
    public @NotNull HandlerList getHandlers() {
        return HANDLERS;
    }

    /** @return The handlers of this event. */
    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
