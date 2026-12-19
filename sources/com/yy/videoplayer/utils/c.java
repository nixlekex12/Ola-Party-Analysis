package com.yy.videoplayer.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    public static String a() {
        String r0 = c();
        if (r0 == null) goto L5;
        return r0;
    L5:
        String r1 = b();
        if (r1 == null) goto L8;
        return r1;
    L8:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static String b() {
        ?? r2 = "/proc/cpuinfo";
        String r3 = "unknown";
        FileReader r5 = new FileReader("/proc/cpuinfo");     // Catch: Throwable -> L43 IOException -> L45
    L80:
        BufferedReader r4 = new BufferedReader(r5);     // Catch: Throwable -> L39 IOException -> L41
        String r6 = "";
    L76:
        r3 = r4.readLine();     // Catch: IOException -> L37 Throwable -> L57
        if (r3 == null) goto L31;
        if (r3.contains("Hardware") == false) goto L76;
        String[] r7 = r3.split(":");     // Catch: IOException -> L37 Throwable -> L57
        if (r7.length != 2) goto L14;
        r6 = r7[1];     // Catch: IOException -> L37 Throwable -> L57
    L16:
        if (r6 == null) goto L76;
        String[] r8 = r6.split(" ");     // Catch: IOException -> L37 Throwable -> L57
        if (r8.length <= 1) goto L25;
        String r9 = r8[r8.length - 1];     // Catch: IOException -> L37 Throwable -> L57
        r4.close();     // Catch: IOException -> L22
        r5.close();     // Catch: IOException -> L22
    L24:
        return r9;
    L22:
        e = move-exception;
        n.c(null, "[Util    ]", "exception:" + e.toString());
        goto L24
    L25:
        String r10 = r8[0];     // Catch: IOException -> L37 Throwable -> L57
        r4.close();     // Catch: IOException -> L28
        r5.close();     // Catch: IOException -> L28
    L30:
        return r10;
    L28:
        e = move-exception;
        n.c(null, "[Util    ]", "exception:" + e.toString());
        goto L30
    L14:
        if (r7.length != 1) goto L16;
        r6 = r7[0];     // Catch: IOException -> L37 Throwable -> L57
        goto L16
    L31:
        r4.close();     // Catch: IOException -> L37 Throwable -> L57
        r5.close();     // Catch: IOException -> L37 Throwable -> L57
        r4.close();     // Catch: IOException -> L34
        r5.close();     // Catch: IOException -> L34
    L56:
        return r3;
    L34:
        e = e;
        StringBuilder r11 = new StringBuilder();
    L36:
        r11.append("exception:");
        r11.append(e.toString());
        n.c(null, "[Util    ]", r11.toString());
    L37:
        e = e;
    L47:
        n.c(null, "[Util    ]", "exception:" + e.toString());     // Catch: Throwable -> L57
        if (r4 != null) goto L67;
    L52:
        if (r5 == null) goto L56;
        r5.close();     // Catch: IOException -> L50
    L50:
        e = e;
        r11 = new StringBuilder();
        goto L36
    L67:
        r4.close();     // Catch: IOException -> L50
        goto L52
    L41:
        e = e;
        r4 = null;
    L39:
        th = th;
        r2 = 0;
    L58:
        if (r2 != 0) goto L77;
    L62:
        if (r5 == null) goto L66;
        r5.close();     // Catch: IOException -> L60
    L60:
        e = move-exception;
        n.c(null, "[Util    ]", "exception:" + e.toString());
    L66:
        throw th;
    L77:
        r2.close();     // Catch: IOException -> L60
    L57:
        th = th;
    L45:
        e = e;
        r4 = null;
        r5 = null;
    L43:
        th = th;
        r2 = 0;
        r5 = null;
        goto L58
    }

    public static String c() {
        Class<?> r3 = Class.forName("android.os.SystemProperties");     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L7 NoSuchMethodException -> L9 ClassNotFoundException -> L11
        return (String) r3.getDeclaredMethod("get", new Class[]{String.class}).invoke(r3, new Object[]{"ro.board.platform"});
    L11:
        e = e;
        StringBuilder r4 = new StringBuilder();
    L13:
        r4.append("getCpuInfo exception:");
        r4.append(e);
        n.e(null, "[Util    ]", r4.toString());
        return null;
    L5:
        e = e;
        r4 = new StringBuilder();
    L9:
        e = e;
        r4 = new StringBuilder();
    L7:
        e = e;
        r4 = new StringBuilder();
        goto L13
    }
}
