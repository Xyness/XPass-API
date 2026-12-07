package fr.xyness.XPass.API;

import java.util.UUID;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Called once a player's pass XP has taken them to a higher tier.
 *
 * <p>Asynchronous: it is called off the server threads, once the database has the change, and
 * the player may have left meanwhile, which is why it carries their UUID and name rather than a
 * {@code Player}.</p>
 */
public class PassTierUpEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final String playerName;
    private final String season;
    private final int previousTier;
    private final int tier;

    /**
     * @param playerId   The player's UUID.
     * @param playerName The player's name.
     * @param season     The season's id.
     * @param previousTier The tier before.
     * @param tier The tier reached.
     */
    public PassTierUpEvent(UUID playerId, String playerName, String season, int previousTier, int tier) {
        super(true);
        this.playerId = playerId;
        this.playerName = playerName;
        this.season = season;
        this.previousTier = previousTier;
        this.tier = tier;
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

    /** @return The tier before. */
    public int getPreviousTier() {
        return previousTier;
    }

    /** @return The tier reached. */
    public int getTier() {
        return tier;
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
