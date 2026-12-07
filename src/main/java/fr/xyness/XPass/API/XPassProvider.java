package fr.xyness.XPass.API;

/**
 * Gives access to the {@link XPassAPI} of the running XPass plugin.
 *
 * <pre>{@code
 * if (XPassProvider.isRegistered()) {
 *     XPassProvider.get().progress(player, "vote", 1);
 * }
 * }</pre>
 *
 * <p>The API is registered while XPass is enabled. A plugin that uses it declares XPass among its
 * dependencies ({@code join-classpath: true} in a {@code paper-plugin.yml}) and does not shade
 * these classes: the one copy that counts is in XPass's own jar.</p>
 */
public final class XPassProvider {

    private static volatile XPassAPI api;

    private XPassProvider() {}

    /**
     * @return The API.
     * @throws IllegalStateException When XPass is not enabled.
     */
    public static XPassAPI get() {
        XPassAPI current = api;
        if (current == null) {
            throw new IllegalStateException("XPass API is not loaded yet!");
        }
        return current;
    }

    /**
     * @return Whether XPass is enabled and its API can be used.
     */
    public static boolean isRegistered() {
        return api != null;
    }

    /**
     * Called by XPass when it starts. Not for other plugins.
     *
     * @param instance The API.
     */
    public static void register(XPassAPI instance) {
        api = instance;
    }

    /** Called by XPass when it stops. Not for other plugins. */
    public static void unregister() {
        api = null;
    }
}
