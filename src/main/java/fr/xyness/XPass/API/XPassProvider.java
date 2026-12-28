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

    /**
     * The revision of this API's contract: 1 for the first one (1.0.0), 2 adds
     * {@link XPassAPI#progressCounted} and {@link #apiVersion()}. Read it with {@link #apiVersion()}, which gives the
     * running XPass's, rather than this constant, which the compiler copies into the caller.
     */
    public static final int API_VERSION = 2;

    private static volatile XPassAPI api;

    private static final StackWalker WALKER = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE);

    private XPassProvider() {}

    /**
     * @return The revision of the API the running XPass ships ({@link #API_VERSION} of its copy). New in revision 2:
     *         an XPass that ships an older API has neither this method nor {@link XPassAPI#progressCounted}, and a
     *         call to them ends in a {@link NoSuchMethodError}.
     */
    public static int apiVersion() {
        return API_VERSION;
    }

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
     * Called by XPass when it starts. Not for other plugins: a call from a class another plugin loaded is refused, so
     * no plugin can put its own API in place of XPass's.
     *
     * @param instance The API.
     * @throws IllegalStateException When called from outside XPass.
     */
    public static void register(XPassAPI instance) {
        checkCaller();
        api = instance;
    }

    /**
     * Called by XPass when it stops. Not for other plugins: a call from a class another plugin loaded is refused.
     *
     * @throws IllegalStateException When called from outside XPass.
     */
    public static void unregister() {
        checkCaller();
        api = null;
    }

    /** Refuses a caller whose class was not loaded with this one, that is from outside the jar that carries the API. */
    private static void checkCaller() {
        // The first frame outside this class: whoever called register() or unregister().
        Class<?> outside = WALKER.walk(frames -> frames.map(StackWalker.StackFrame::getDeclaringClass)
                .filter(type -> type != XPassProvider.class).findFirst().orElse(XPassProvider.class));
        if (outside.getClassLoader() != XPassProvider.class.getClassLoader()) {
            throw new IllegalStateException("Only XPass registers its API (called from " + outside.getName() + ").");
        }
    }
}
