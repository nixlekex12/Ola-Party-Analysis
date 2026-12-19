package com.duowan.sword.plugin.trace.util;

import android.app.Activity;
import android.util.ArrayMap;
import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.d;
import java.lang.reflect.Field;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static int[] a(int r7) {
        int r3 = Integer.MIN_VALUE;
        int r4 = Integer.MAX_VALUE;
        String[] r8 = d.a.b(String.format("/proc/%s/stat", new Object[]{Integer.valueOf(r7)})).trim().split(" ");     // Catch: Exception -> L8
        if (r8.length < 19) goto L7;
        r3 = Integer.parseInt(r8[17].trim());     // Catch: Exception -> L8
        r4 = Integer.parseInt(r8[18].trim());     // Catch: Exception -> L8
    L7:
        return new int[]{r3, r4};
    L9:
        return new int[]{r3, Integer.MAX_VALUE};
    }

    public static String b() {
        long r2 = System.currentTimeMillis();
        Class<?> r7 = Class.forName("android.app.ActivityThread");     // Catch: Throwable -> L16 Exception -> L18
        Object r8 = r7.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);     // Catch: Throwable -> L16 Exception -> L18
        Field r9 = r7.getDeclaredField("mActivities");     // Catch: Throwable -> L16 Exception -> L18
        r9.setAccessible(true);     // Catch: Throwable -> L16 Exception -> L18
        ArrayMap r10 = (ArrayMap) r9.get(r8);     // Catch: Throwable -> L16 Exception -> L18
        if (r10.size() >= 1) goto L7;
        s.a("Utils", "[getTopActivityName] Cost:%s", new Object[]{Long.valueOf(System.currentTimeMillis() - r2)});
        return null;
    L7:
        Iterator r11 = r10.values().iterator();     // Catch: Throwable -> L16 Exception -> L18
    L9:
        if (r11.hasNext() == false) goto L15;
        Object r12 = r11.next();     // Catch: Throwable -> L16 Exception -> L18
        Class<?> r13 = r12.getClass();     // Catch: Throwable -> L16 Exception -> L18
        Field r14 = r13.getDeclaredField("paused");     // Catch: Throwable -> L16 Exception -> L18
        r14.setAccessible(true);     // Catch: Throwable -> L16 Exception -> L18
        if (r14.getBoolean(r12) == true) goto L9;
        Field r15 = r13.getDeclaredField("activity");     // Catch: Throwable -> L16 Exception -> L18
        r15.setAccessible(true);     // Catch: Throwable -> L16 Exception -> L18
        String r4 = ((Activity) r15.get(r12)).getClass().getName();     // Catch: Throwable -> L16 Exception -> L18
        s.a("Utils", "[getTopActivityName] Cost:%s", new Object[]{Long.valueOf(System.currentTimeMillis() - r2)});
        return r4;
    L15:
        s.a("Utils", "[getTopActivityName] Cost:%s", new Object[]{Long.valueOf(System.currentTimeMillis() - r2)});
    L21:
        return null;
    L16:
        th = move-exception;
        s.a("Utils", "[getTopActivityName] Cost:%s", new Object[]{Long.valueOf(System.currentTimeMillis() - r2)});
        throw th;
    L18:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L16
        s.a("Utils", "[getTopActivityName] Cost:%s", new Object[]{Long.valueOf(System.currentTimeMillis() - r2)});
        goto L21
    }
}
