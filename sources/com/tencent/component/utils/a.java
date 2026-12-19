package com.tencent.component.utils;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static volatile List<b> a;

    /* JADX INFO: renamed from: com.tencent.component.utils.a$a, reason: collision with other inner class name */
    class C0614a implements FilenameFilter {
        C0614a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r3, String r4) {
            if (r4.startsWith("cpu") == true) goto L5;
            return false;
        L5:
            int r5 = 3;
        L7:
            if (r5 >= r4.length()) goto L12;
            if (Character.isDigit(r4.charAt(r5)) == false) goto L10;
            r5 = r5 + 1;
            goto L7
        L10:
            return false;
        L12:
            return true;
        }
    }

    static final class b {
        public final int a;
        public final float b;

        b(int r1, float r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    private a() {
    }

    private static List<b> a() {
        ArrayList r0 = new ArrayList();
        int r1 = c();
        if (r1 == 0) goto L19;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L19;
        long r3 = 0;
        BufferedReader r6 = new BufferedReader(new FileReader("/sys/devices/system/cpu/cpu" + r2 + "/cpufreq/cpuinfo_max_freq"));     // Catch: Throwable -> L12
        r3 = Long.parseLong(r6.readLine());     // Catch: Throwable -> L10
    L15:
        c.a(r6);
        r0.add(new b(r2, r3));
        r2 = r2 + 1;
    L10:
        Throwable th = th;
    L20:
        d.h("CpuUtils", "fail to obtain cpu max frequency", th);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        c.a(r6);
        throw th;
    L12:
        th = move-exception;
        r6 = null;
        th = th;
    L19:
        return r0;
    }

    private static List<b> b() {
        ArrayList r0 = new ArrayList();
        BufferedReader r1 = null;
        BufferedReader r2 = new BufferedReader(new FileReader("/proc/cpuinfo"));     // Catch: Throwable -> L35
        int r5 = -1;
        float r6 = -1.0f;
    L36:
        String r7 = r2.readLine();     // Catch: Throwable -> L32
        if (r7 == null) goto L31;
        StringTokenizer r8 = new StringTokenizer(r7, ":\n\r");     // Catch: Throwable -> L32
        if (r8.hasMoreTokens() == false) goto L10;
        String r9 = r8.nextToken();     // Catch: Throwable -> L32
    L12:
        if (r8.hasMoreTokens() == false) goto L14;
        String r10 = r8.nextToken();     // Catch: Throwable -> L32
    L16:
        if (TextUtils.isEmpty(r9) == true) goto L36;
        if (TextUtils.isEmpty(r10) == true) goto L36;
        String r11 = r9.trim();     // Catch: Throwable -> L32
        String r12 = r10.trim();     // Catch: Throwable -> L32
        if ("processor".equals(r11) == false) goto L24;
        r5 = g.b(r12, -1);     // Catch: Throwable -> L32
    L26:
        if (r5 < 0) goto L36;
        if (r6 < 0.0f) goto L36;
        r0.add(new b(r5, r6 * 1000.0f));     // Catch: Throwable -> L32
        r6 = -1;
        r5 = -1;
        goto L36
    L24:
        if ("cpu MHz".equals(r11) == false) goto L26;
        r6 = g.a(r12, -1.0f);     // Catch: Throwable -> L32
        goto L26
    L14:
        r10 = null;
        goto L16
    L10:
        r9 = null;
        goto L12
    L31:
        c.a(r2);
    L34:
        return r0;
    L32:
        r1 = r2;
    L33:
        c.a(r1);
        goto L34
    }

    private static int c() {
        return new File("/sys/devices/system/cpu/").list(new C0614a()).length;
    L4:
        e = move-exception;
        d.h("CpuUtils", "fail to obtain cpu core num", e);
        return 0;
    }

    public static int d() {
        return e().size();
    }

    private static List<b> e() {
        if (a != null) goto L17;
        monitor-enter(a.class);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L11;
        a = a();     // Catch: Throwable -> L13
        if (a.isEmpty() == false) goto L11;
        a = b();     // Catch: Throwable -> L13
    L11:
        monitor-exit(a.class);     // Catch: Throwable -> L13
    L17:
        return a;
    }
}
