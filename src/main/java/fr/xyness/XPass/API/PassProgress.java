package fr.xyness.XPass.API;

import java.util.UUID;

/**
 * Where a player stands in a season.
 *
 * @param player  The player's UUID.
 * @param season  The season's id.
 * @param xp      The pass XP earned this season.
 * @param tier    The tier that XP reaches, 0 before the first.
 * @param premium Whether the player has the premium pass of the season.
 */
public record PassProgress(UUID player, String season, long xp, int tier, boolean premium) {
}
