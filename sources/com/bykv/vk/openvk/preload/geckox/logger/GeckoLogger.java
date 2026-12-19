package com.bykv.vk.openvk.preload.geckox.logger;

/* JADX INFO: loaded from: classes.dex */
public class GeckoLogger {
    private static boolean DEBUG;
    private static Logger sLogger;

    static {
        sLogger = new DefaultLogger();
    }

    public GeckoLogger() {
    }

    public static void d(String r1, Object... r2) {
        if (DEBUG == false) goto L9;
        Logger r0 = sLogger;
        if (r0 == null) goto L10;
        r0.d(r1, r2);
        return;
    L10:
        return;
    }

    public static void disable() {
        DEBUG = false;
    }

    public static void e(String r1, String r2, Throwable r3) {
        if (DEBUG == false) goto L9;
        Logger r0 = sLogger;
        if (r0 == null) goto L10;
        r0.e(r1, r2, r3);
        return;
    L10:
        return;
    }

    public static void enable() {
        DEBUG = true;
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public static void redirect(Logger r0) {
        sLogger = r0;
    }

    public static void w(String r1, String r2) {
        if (DEBUG == false) goto L9;
        Logger r0 = sLogger;
        if (r0 == null) goto L10;
        r0.w(r1, r2);
        return;
    L10:
        return;
    }

    public static void w(String r1, String r2, Throwable r3) {
        if (DEBUG == false) goto L9;
        Logger r0 = sLogger;
        if (r0 == null) goto L10;
        r0.w(r1, r2, r3);
        return;
    L10:
        return;
    }
}
