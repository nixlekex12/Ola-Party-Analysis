package org.cocos2dx.lib;

import com.yy.webgame.runtime.GameLauncher;

/* JADX INFO: loaded from: classes11.dex */
public final class Log {
    private Log() {
    }

    public static void d(String r1, String r2) {
        logMessage(3, r1, r2);
    }

    public static void d(String r1, String r2, Throwable r3) {
        logMessage(3, r1, r2, r3);
    }

    public static void e(String r1, String r2) {
        logMessage(6, r1, r2);
    }

    public static void e(String r1, String r2, Throwable r3) {
        logMessage(6, r1, r2, r3);
    }

    public static void i(String r1, String r2) {
        logMessage(4, r1, r2);
    }

    public static void i(String r1, String r2, Throwable r3) {
        logMessage(4, r1, r2, r3);
    }

    public static void logMessage(int r1, String r2, String r3) {
        GameLauncher.ILogger r0 = GameLauncher.getLogger();
        if (r0 == null) goto L6;
        r0.onLogMessage(r1, r2, r3);
        return;
    L6:
        if (r1 != 2) goto L8;
        return;
    L8:
        if (r1 != 3) goto L10;
        return;
    L10:
        if (r1 != 4) goto L12;
    L18:
        android.util.Log.i(r2, r3);
        return;
    L12:
        if (r1 != 5) goto L14;
        android.util.Log.w(r2, r3);
        return;
    L14:
        if (r1 != 6) goto L18;
        android.util.Log.e(r2, r3);
    }

    public static void logMessage(int r1, String r2, String r3, Throwable r4) {
        GameLauncher.ILogger r0 = GameLauncher.getLogger();
        if (r0 == null) goto L6;
        r0.onLogMessage(r1, r2, r3, r4);
        return;
    L6:
        if (r1 != 2) goto L8;
        return;
    L8:
        if (r1 != 3) goto L10;
        return;
    L10:
        if (r1 != 4) goto L12;
        android.util.Log.i(r2, r3, r4);
        return;
    L12:
        if (r1 == 5) goto L14;
        android.util.Log.e(r2, r3, r4);
        return;
    L14:
        android.util.Log.w(r2, r3, r4);
    }

    public static void v(String r1, String r2) {
        logMessage(2, r1, r2);
    }

    public static void v(String r1, String r2, Throwable r3) {
        logMessage(2, r1, r2, r3);
    }

    public static void w(String r1, String r2) {
        logMessage(5, r1, r2);
    }

    public static void w(String r1, String r2, Throwable r3) {
        logMessage(5, r1, r2, r3);
    }
}
