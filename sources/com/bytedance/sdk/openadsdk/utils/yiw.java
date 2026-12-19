package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.yiw$1, reason: invalid class name */
    static class AnonymousClass1 implements FilenameFilter {
        private final Pattern pvs;

        AnonymousClass1() {
            this.pvs = Pattern.compile("^cpu[0-9]+$");
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r1, String r2) {
            return this.pvs.matcher(r2).matches();
        }
    }

    public static int icD(int r7) {
        FileReader r0 = null;
        BufferedReader r1 = null;
        int r2 = 0;
    L3:
        r7 = r7 - 1;
        if (r7 < 0) goto L37;
        FileReader r3 = new FileReader("/sys/devices/system/cpu/cpu" + r7 + "/cpufreq/cpuinfo_min_freq");     // Catch: Throwable -> L22
        BufferedReader r4 = new BufferedReader(r3);     // Catch: Throwable -> L20
        String r5 = r4.readLine();     // Catch: Throwable -> L18
        if (TextUtils.isEmpty(r5) == true) goto L39;
        int r6 = Integer.parseInt(r5);     // Catch: Throwable -> L18
        if (r6 < r2) goto L13;
        if (r2 != 0) goto L39;
    L13:
        r2 = r6;
    L39:
        r4.close();     // Catch: Exception -> L16
        r3.close();     // Catch: Exception -> L16
    L17:
        r1 = r4;
        r0 = r3;
    L18:
        Throwable th = th;
        BufferedReader r8 = r4;
        r0 = r3;
    L47:
        com.bytedance.sdk.component.utils.Ju.pvs("CpuUtils", th.getMessage());     // Catch: Throwable -> L31
        if (r8 != null) goto L49;
    L28:
        if (r0 == null) goto L30;
        r0.close();     // Catch: Exception -> L27
    L30:
        r1 = r8;
        goto L3
    L49:
        r8.close();     // Catch: Exception -> L27
    L31:
        th = move-exception;
        if (r8 != null) goto L45;
    L34:
        if (r0 == null) goto L36;
        r0.close();     // Catch: Exception -> L38
    L36:
        throw th;
    L45:
        r8.close();     // Catch: Exception -> L38
    L20:
        th = move-exception;
        BufferedReader r9 = r1;
        th = th;
        r0 = r3;
        r8 = r9;
    L22:
        th = move-exception;
        r8 = r1;
        th = th;
        goto L47
    L37:
        return r2;
    }

    public static int icD(Context r2) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r2).icD("cpu_max_frequency", 0);
    }

    public static int pvs() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 0);
    }

    public static int pvs(int r7) {
        FileReader r0 = null;
        BufferedReader r1 = null;
        int r2 = 0;
    L3:
        r7 = r7 - 1;
        if (r7 < 0) goto L35;
        FileReader r3 = new FileReader("/sys/devices/system/cpu/cpu" + r7 + "/cpufreq/cpuinfo_max_freq");     // Catch: Throwable -> L20
        BufferedReader r4 = new BufferedReader(r3);     // Catch: Throwable -> L18
        String r5 = r4.readLine();     // Catch: Throwable -> L16
        if (TextUtils.isEmpty(r5) == true) goto L41;
        int r6 = Integer.parseInt(r5);     // Catch: Throwable -> L16
        if (r6 <= r2) goto L41;
        r2 = r6;
    L41:
        r4.close();     // Catch: Exception -> L14
        r3.close();     // Catch: Exception -> L14
    L15:
        r1 = r4;
        r0 = r3;
    L16:
        Throwable th = th;
        BufferedReader r8 = r4;
        r0 = r3;
    L45:
        com.bytedance.sdk.component.utils.Ju.pvs("CpuUtils", th.getMessage());     // Catch: Throwable -> L29
        if (r8 != null) goto L37;
    L26:
        if (r0 == null) goto L28;
        r0.close();     // Catch: Exception -> L25
    L28:
        r1 = r8;
        goto L3
    L37:
        r8.close();     // Catch: Exception -> L25
    L29:
        th = move-exception;
        if (r8 != null) goto L49;
    L32:
        if (r0 == null) goto L34;
        r0.close();     // Catch: Exception -> L36
    L34:
        throw th;
    L49:
        r8.close();     // Catch: Exception -> L36
    L18:
        th = move-exception;
        BufferedReader r9 = r1;
        th = th;
        r0 = r3;
        r8 = r9;
    L20:
        th = move-exception;
        r8 = r1;
        th = th;
        goto L45
    L35:
        return r2;
    }

    public static int pvs(Context r2) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r2).icD("cpu_count", 0);
    }

    public static int vG(Context r2) {
        return com.bytedance.sdk.openadsdk.core.vG.pvs(r2).icD("cpu_min_frequency", 0);
    }
}
