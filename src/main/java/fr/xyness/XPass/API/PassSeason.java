package fr.xyness.XPass.API;

import java.time.Instant;

/**
 * A season of the pass.
 *
 * @param id    Its id: the name of its file, without {@code .yml}.
 * @param name  Its name, without colours.
 * @param start When it starts.
 * @param end   When it ends.
 * @param tiers How many tiers it has.
 */
public record PassSeason(String id, String name, Instant start, Instant end, int tiers) {
}
