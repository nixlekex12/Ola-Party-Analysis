package com.tencent.monet.e;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static String a = "";

    @NonNull
    public static synchronized String a() {
        monitor-enter(c.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (TextUtils.isEmpty(a) == false) goto L7;
        a = e();     // Catch: Throwable -> L10
    L7:
        String r1 = a.replace(" ", "").replace(",", "");     // Catch: Throwable -> L10
        monitor-exit(c.class);
        return r1;
    }

    @NonNull
    private static String b(@NonNull InputStreamReader r7) {
        BufferedReader r2 = new BufferedReader(r7);
        String r3 = "";
    L37:
        String r4 = r2.readLine();     // Catch: Throwable -> L21 IOException -> L23
        if (TextUtils.isEmpty(r4) == false) goto L7;
    L39:
        r2.close();     // Catch: Exception -> L18
    L29:
        return r3;
    L18:
        e = e;
        StringBuilder r5 = new StringBuilder();
    L20:
        r5.append("getCpuInfo, ex=");
        r5.append(e.toString());
        b.g("MonetUtils", r5.toString());
        goto L29
    L7:
        if (r4.startsWith("Hardware") == false) goto L39;
        int r6 = r4.indexOf(":");     // Catch: Throwable -> L21 IOException -> L23
        if (r6 <= 1) goto L37;
        r3 = r4.substring(r6 + 1).trim().replace(" ", "");     // Catch: Throwable -> L21 IOException -> L23
    L23:
        e = move-exception;
        b.g("MonetUtils", "getCpuInfo, ex=" + e.toString());     // Catch: Throwable -> L21
        r2.close();     // Catch: Exception -> L27
    L27:
        e = e;
        r5 = new StringBuilder();
    L21:
        th = move-exception;
        r2.close();     // Catch: Exception -> L32
    L34:
        throw th;
    L32:
        e = move-exception;
        b.g("MonetUtils", "getCpuInfo, ex=" + e.toString());
        goto L34
    }

    @NonNull
    public static String c() {
        String r0 = Build.MODEL;
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return "";
    L6:
        return r0;
    }

    @NonNull
    public static String d() {
        String r0 = Build.MANUFACTURER;
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return "";
    L6:
        return r0;
    }

    @NonNull
    private static String e() {
        InputStreamReader r2 = null;
    L18:
        th = th;
        FileInputStream r4 = null;
    L44:
        b.g("MonetUtils", "getCpuInfo, ex=" + th.toString());     // Catch: Throwable -> L32
        if (r2 != null) goto L50;
    L25:
        if (r4 == null) goto L29;
        r4.close();     // Catch: IOException -> L23
    L23:
        e = move-exception;
        b.g("MonetUtils", "getCpuInfo, ex=" + e.toString());
    L29:
        String r3 = "";
    L30:
        b.f("MonetUtils", "getCpuInfo,name=" + r3);
        return r3;
    L50:
        r2.close();     // Catch: IOException -> L23
    L32:
        th = move-exception;
        if (r2 != null) goto L54;
    L37:
        if (r4 == null) goto L41;
        r4.close();     // Catch: IOException -> L35
    L35:
        e = move-exception;
        b.g("MonetUtils", "getCpuInfo, ex=" + e.toString());
    L41:
        throw th;
    L54:
        r2.close();     // Catch: IOException -> L35
        goto L37
    L5:
        FileInputStream r5 = new FileInputStream("/proc/cpuinfo");     // Catch: Throwable -> L18
    L16:
        th = move-exception;
        r4 = r5;
        th = th;
        goto L44
    L8:
        InputStreamReader r6 = new InputStreamReader(r5, "UTF-8");     // Catch: Throwable -> L16
        r3 = b(r6);     // Catch: Throwable -> L14
        r6.close();     // Catch: IOException -> L12
        r5.close();     // Catch: IOException -> L12
    L12:
        e = move-exception;
        b.g("MonetUtils", "getCpuInfo, ex=" + e.toString());
    L14:
        th = move-exception;
        th = th;
        r2 = r6;
        r4 = r5;
        goto L44
    }
}
