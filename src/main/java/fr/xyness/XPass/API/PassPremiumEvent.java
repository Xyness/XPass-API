package fr.xyness.XPass.API;

import java.util.UUID;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

/**
 * Called once the premium pass of a season has been given to a player or taken back.
 *
 * <p>Asynchronous: it is called off the server threads, once the database has the change, and
 * the player may have left meanwhile, which is why it carries their UUID and name rather than a
 * {@code Player}.</p>
 */
public class PassPremiumEvent extends Event {

    private static final HandlerList HANDLERS = new HandlerList();

    private final UUID playerId;
    private final String playerName;
    private final String season;
    private final boolean premium;
    private final String source;

    /**
     * @param playerId   The player's UUID.
     * @param playerName The player's name.
     * @param season     The season's id.
     * @param premium {@code true} when it was given, {@code false} when it was taken back.
     * @param source How: permission, command, purchase, ticket, dashboard or api.
     */
    public PassPremiumEvent(UUID playerId, String playerName, String season, boolean premium, String source) {
        super(true);
        this.playerId = playerId;
        this.playerName = playerName;
        this.season = season;
        this.premium = premium;
        this.source = source;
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

    /** @return {@code true} when it was given, {@code false} when it was taken back. */
    public boolean isPremium() {
        return premium;
    }

    /** @return How: permission, command, purchase, ticket, dashboard or api. */
    public String getSource() {
        return source;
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
