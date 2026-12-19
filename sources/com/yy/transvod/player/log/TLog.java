package com.yy.transvod.player.log;

import android.util.Log;
import com.yy.transvod.preference.OnLogCallback;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class TLog {
    private static Charset mCharset;
    private static CharsetDecoder mDecoder;
    private static AtomicInteger mLogLevel;
    private static OnLogCallback mLogger;
    private static boolean sIsDebug;

    static {
        Charset r0 = Charset.forName("UTF-8");
        mCharset = r0;
        mDecoder = r0.newDecoder();
        mLogLevel = new AtomicInteger(4);
        sIsDebug = false;
    }

    public TLog() {
    }

    public static void debug(Object r2, String r3) {
        if (mLogLevel.get() > 3) goto L8;
        String r4 = formatLogString(objClassName(r2), r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L9;
        r5.onDebugLog("[vod-java]", r4);
        return;
    L9:
        return;
    }

    public static void debug(String r2, String r3) {
        if (mLogLevel.get() > 3) goto L8;
        String r4 = formatLogString(r2, r3);
        OnLogCallback r0 = mLogger;
        if (r0 == null) goto L9;
        r0.onDebugLog(r2, r4);
        return;
    L9:
        return;
    }

    public static void error(Object r2, String r3) {
        if (mLogLevel.get() > 6) goto L9;
        String r4 = formatLogString(objClassName(r2), r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L7;
        r5.onErrorLog("[vod-java]", r4);
        return;
    L7:
        Log.e("[vod-java]", r4);
        return;
    }

    public static void error(String r2, String r3) {
        if (mLogLevel.get() > 6) goto L9;
        String r4 = formatLogString(r2, r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L7;
        r5.onErrorLog("[vod-java]", r4);
        return;
    L7:
        Log.e("[vod-java]", r4);
        return;
    }

    private static String formatLogString(String r3, String r4) {
        return Thread.currentThread().getId() + "/" + r3 + ": " + r4;
    }

    public static void info(Object r2, String r3) {
        if (mLogLevel.get() > 4) goto L9;
        String r4 = formatLogString(objClassName(r2), r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L7;
        r5.onInfoLog("[vod-java]", r4);
        return;
    L7:
        Log.i("[vod-java]", r4);
        return;
    }

    public static void info(String r2, String r3) {
        if (mLogLevel.get() > 4) goto L9;
        String r4 = formatLogString(r2, r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L7;
        r5.onInfoLog("[vod-java]", r4);
        return;
    L7:
        Log.i("[vod-java]", r4);
        return;
    }

    public static boolean isDebug() {
        return sIsDebug;
    }

    private static native void nativeSetLevel(int r0);

    private static String objClassName(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        return r1.getClass().getSimpleName();
    }

    public static void registerLogger(Object r0) {
        mLogger = (OnLogCallback) r0;
    }

    public static void setIsDebug(boolean r1) {
        if (sIsDebug == true) goto L6;
        sIsDebug = r1;
        return;
    }

    public static void setLevel(int r1) {
        mLogLevel.set(r1);
        nativeSetLevel(r1);
    }

    public static void traceLog(Object r1, String r2, String r3) {
        if (mLogLevel.get() > 3) goto L8;
        String r4 = "[vod-java]" + r2;
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L9;
        r5.onDebugLog(r4, r3);
        return;
    L9:
        return;
    }

    public static void warn(Object r2, String r3) {
        if (mLogLevel.get() > 5) goto L9;
        String r4 = formatLogString(objClassName(r2), r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L7;
        r5.onWarnLog("[vod-java]", r4);
        return;
    L7:
        Log.w("[vod-java]", r4);
        return;
    }

    public static void warn(String r2, String r3) {
        if (mLogLevel.get() > 5) goto L9;
        String r4 = formatLogString(r2, r3);
        OnLogCallback r5 = mLogger;
        if (r5 == null) goto L7;
        r5.onWarnLog("[vod-java]", r4);
        return;
    L7:
        Log.w("[vod-java]", r4);
        return;
    }

    private static void yylog(int r5, ByteBuffer r6, ByteBuffer r7) {
        String r8 = mDecoder.decode(r6).toString();     // Catch: CharacterCodingException -> L27
        String r9 = mDecoder.decode(r7).toString();     // Catch: CharacterCodingException -> L27
        if (mLogLevel.get() > r5) goto L30;
        OnLogCallback r0 = mLogger;     // Catch: CharacterCodingException -> L27
        if (r0 != null) goto L7;
        if (r5 == 4) goto L25;
        if (r5 == 5) goto L24;
        if (r5 != 6) goto L30;
        Log.e(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L24:
        Log.w(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L25:
        Log.i(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L7:
        if (r5 != 2) goto L9;
        r0.onVerboseLog(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L9:
        if (r5 == 3) goto L17;
        if (r5 == 4) goto L16;
        if (r5 == 5) goto L15;
        if (r5 != 6) goto L30;
        r0.onErrorLog(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L15:
        r0.onWarnLog(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L16:
        r0.onInfoLog(r8, r9);     // Catch: CharacterCodingException -> L27
        goto L30
    L17:
        r0.onDebugLog(r8, r9);     // Catch: CharacterCodingException -> L27
    L30:
        return;
    L27:
        e = move-exception;
        e.printStackTrace();
    }
}
