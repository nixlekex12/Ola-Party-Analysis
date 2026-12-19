package com.tradplus.ads.base.common;

import android.content.Context;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class SPCacheUtil {
    private static Map<String, Map<String, Object>> mSPCacheMap;

    static {
        mSPCacheMap = new ConcurrentHashMap();
    }

    public SPCacheUtil() {
    }

    public static void clear(Context r1, String r2) {
        if (mSPCacheMap.get(r2) == null) goto L5;
        mSPCacheMap.get(r2).clear();
    L5:
        SPUtil.clear(r1, r2);
    }

    public static boolean getBoolean(Context r1, String r2, String r3, boolean r4) {
        return ((Boolean) getSPCache(r1, r2, r3, Boolean.valueOf(r4))).booleanValue();
    L4:
        th = move-exception;
        th.printStackTrace();
        return r4;
    }

    public static int getInt(Context r1, String r2, String r3, int r4) {
        return ((Integer) getSPCache(r1, r2, r3, Integer.valueOf(r4))).intValue();
    L4:
        th = move-exception;
        th.printStackTrace();
        return r4;
    }

    public static Long getLong(Context r1, String r2, String r3, long r4) {
        return (Long) getSPCache(r1, r2, r3, Long.valueOf(r4));
    L4:
        th = move-exception;
        th.printStackTrace();
        return Long.valueOf(r4);
    }

    private static Object getSPCache(Context r3, String r4, String r5, Object r6) {
        Map<String, Object> r0 = mSPCacheMap.get(r4);
        if (r0 != null) goto L5;
    L8:
        if (r0 != null) goto L19;
        monitor-enter(SPCacheUtil.class);
        if (r0 == null) goto L36;
    L13:
        monitor-exit(SPCacheUtil.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L36:
        ConcurrentHashMap r1 = new ConcurrentHashMap();     // Catch: Throwable -> L15
        mSPCacheMap.put(r4, r1);     // Catch: Throwable -> L15
    L19:
        if ((r6 instanceof String) == false) goto L23;
        String r7 = (String) r6;
    L35:
        return SPUtil.getString(r3, r4, r5, r7);
    L23:
        if ((r6 instanceof Integer) == false) goto L26;
        return Integer.valueOf(SPUtil.getInt(r3, r4, r5, ((Integer) r6).intValue()));
    L26:
        if ((r6 instanceof Boolean) == false) goto L29;
        return Boolean.valueOf(SPUtil.getBoolean(r3, r4, r5, ((Boolean) r6).booleanValue()));
    L29:
        if ((r6 instanceof Long) == false) goto L32;
        return SPUtil.getLong(r3, r4, r5, Long.valueOf(((Long) r6).longValue()));
    L32:
        if ((r6 instanceof Float) == true) goto L41;
        r7 = r6.toString();
        goto L35
    L41:
        return Float.valueOf(SPUtil.getFloat(r3, r4, r5, ((Float) r6).floatValue()));
    L5:
        if (r0.get(r5) == null) goto L8;
        return r0.get(r5);
    }

    public static String getString(Context r0, String r1, String r2, String r3) {
        return (String) getSPCache(r0, r1, r2, r3);
    L4:
        th = move-exception;
        th.printStackTrace();
        return r3;
    }

    public static void putBoolean(Context r0, String r1, String r2, boolean r3) {
        putSPCache(r0, r1, r2, Boolean.valueOf(r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    public static void putInt(Context r0, String r1, String r2, int r3) {
        putSPCache(r0, r1, r2, Integer.valueOf(r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    public static void putLong(Context r0, String r1, String r2, long r3) {
        putSPCache(r0, r1, r2, Long.valueOf(r3));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }

    private static void putSPCache(Context r3, String r4, String r5, Object r6) {
        Map<String, Object> r0 = mSPCacheMap.get(r4);
        if (r0 != null) goto L14;
        monitor-enter(SPCacheUtil.class);
        if (r0 == null) goto L32;
    L8:
        monitor-exit(SPCacheUtil.class);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    L32:
        r0 = new ConcurrentHashMap();     // Catch: Throwable -> L10
        mSPCacheMap.put(r4, r0);     // Catch: Throwable -> L10
    L14:
        if ((r6 instanceof String) == false) goto L18;
        String r1 = (String) r6;
    L16:
        SPUtil.putString(r3, r4, r5, r1);
    L30:
        r0.put(r5, r6);
        return;
    L18:
        if ((r6 instanceof Integer) == false) goto L21;
        SPUtil.putInt(r3, r4, r5, ((Integer) r6).intValue());
        goto L30
    L21:
        if ((r6 instanceof Boolean) == false) goto L24;
        SPUtil.putBoolean(r3, r4, r5, ((Boolean) r6).booleanValue());
        goto L30
    L24:
        if ((r6 instanceof Long) == false) goto L27;
        SPUtil.putLong(r3, r4, r5, ((Long) r6).longValue());
        goto L30
    L27:
        if ((r6 instanceof Float) == false) goto L29;
        SPUtil.putFloat(r3, r4, r5, ((Float) r6).floatValue());
        goto L30
    L29:
        r1 = r6.toString();
        goto L16
    }

    public static void putString(Context r0, String r1, String r2, String r3) {
        putSPCache(r0, r1, r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        th.printStackTrace();
    }
}
