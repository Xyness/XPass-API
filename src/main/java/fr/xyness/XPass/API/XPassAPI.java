package fr.xyness.XPass.API;

import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

import org.bukkit.entity.Player;

/**
 * What another plugin can read from XPass and ask of it.
 *
 * <p>Reached through {@link XPassProvider#get()} while XPass is enabled.</p>
 */
public interface XPassAPI {

    /**
     * The season running now.
     *
     * @return The season, or empty between two seasons.
     */
    Optional<PassSeason> currentSeason();

    /**
     * Where a player stands in the season running now: their pass XP, their tier, their premium.
     *
     * <p>Read from memory for a player online on this server, from the database otherwise.</p>
     *
     * @param player The player's UUID.
     * @return Their progress, or empty between two seasons.
     */
    CompletableFuture<Optional<PassProgress>> progress(UUID player);

    /**
     * Moves on the custom missions a player has running that count {@code name}: a vote, a quest
     * of another plugin, anything the server wants to reward.
     *
     * <p>A mission of type {@code custom} names what it counts in its {@code targets}. Safe to call
     * from any thread. Nothing happens for a player who is away from the keyboard, in a world the
     * mission leaves out, or between two seasons.</p>
     *
     * @param player The player.
     * @param name   What happened, as the missions name it (case does not matter).
     * @param amount How much, at least 1.
     */
    void progress(Player player, String name, long amount);

    /**
     * Gives a player pass XP outside of any mission. Their bonuses do not apply.
     *
     * @param player The player's UUID; they may be offline.
     * @param xp     The XP to add, at least 1.
     * @param reason What it is for, kept in the history.
     * @return Whether the XP was written; {@code false} between two seasons.
     */
    CompletableFuture<Boolean> giveXp(UUID player, long xp, String reason);

    /**
     * Gives or takes back the premium pass of the season running now.
     *
     * @param player  The player's UUID; they may be offline.
     * @param premium {@code true} to give it, {@code false} to take it back.
     * @return Whether anything changed; {@code false} between two seasons.
     */
    CompletableFuture<Boolean> setPremium(UUID player, boolean premium);
}
