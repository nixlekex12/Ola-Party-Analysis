package com.applovin.impl.sdk;

import com.applovin.impl.oj;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.zp;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NativeCrashReporter {
    private static boolean a;
    private static boolean b;
    private static final NativeCrashReporter c = null;

    static {
        c = new NativeCrashReporter();
    }

    private NativeCrashReporter() {
    }

    public static void a(k r5) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (((Boolean) r5.a(oj.A4)).booleanValue() == true) goto L20;
        if (zp.i(k.k()) == true) goto L20;
        if (b == false) goto L53;
        c.disable();     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        r5.L();
        if (t.a() == false) goto L17;
        r5.L().a("NativeCrashReporter", "Failed to disable native crash reporter", th);
    L17:
        r5.B().a("NativeCrashReporter", "disableInstance", th);
        return;
    L53:
        return;
    L20:
        if (a() == true) goto L22;
        return;
    L22:
        List r0 = r5.c(oj.B4);
        int[] r2 = new int[r0.size()];
        int r3 = 0;
    L24:
        if (r3 >= r0.size()) goto L27;
        r2[r3] = Integer.parseInt((String) r0.get(r3));     // Catch: NumberFormatException -> L44
    L26:
        r3 = r3 + 1;
        goto L24
    L27:
        File r1 = new File(k.k().getCacheDir(), "al-reports");
        if (r1.exists() == false) goto L31;
        a(r1, r5);
    L47:
        c.enable(r1.getAbsolutePath(), r2);     // Catch: Throwable -> L38
        return;
    L38:
        th = move-exception;
        r5.L();
        if (t.a() == false) goto L42;
        r5.L().a("NativeCrashReporter", "Failed to enable native crash reporter", th);
    L42:
        r5.B().a("NativeCrashReporter", "enableInstance", th);
        return;
    L31:
        if (r1.mkdir() == true) goto L47;
        r5.L();
        if (t.a() == false) goto L55;
        r5.L().b("NativeCrashReporter", "Failed to create reports directory");
        return;
    }

    private static void a(File r10, k r11) {
        File[] r12 = r10.listFiles();
        if (r12 != null) goto L5;
        return;
    L5:
        int r1 = r12.length;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L32;
        File r4 = r12[r3];
        String r5 = r11.D().e(r4);
        if (StringUtils.isValidString(r5) == false) goto L18;
        String[] r6 = r5.split("@@@@@", 3);
        if (r6.length != 3) goto L18;
        HashMap r7 = new HashMap();
        r7.put("error_message", r6[0]);
        r7.put("details", r6[1]);
        r11.B().a(o.b.n, symbolicateSource(r6[2]), r7);     // Catch: Throwable -> L14
    L33:
    L27:
        th = move-exception;
        r11.L();
        if (t.a() == false) goto L31;
        r11.L().a("NativeCrashReporter", "Failed to delete native crash report: " + r4.getAbsolutePath(), th);
    L31:
        r3 = r3 + 1;
        goto L6
    L22:
        if (r4.delete() == true) goto L31;
        r11.L();     // Catch: Throwable -> L27
        if (t.a() == false) goto L31;
        r11.L().b("NativeCrashReporter", "Failed to delete native crash report: " + r4.getAbsolutePath());     // Catch: Throwable -> L27
    L14:
        th = move-exception;
        r11.L();
        if (t.a() == false) goto L33;
        r11.L().a("NativeCrashReporter", "Failed to symbolicate native crash report", th);
    L18:
        r11.L();
        if (t.a() == false) goto L33;
        r11.L().b("NativeCrashReporter", "Failed to read native crash error report: " + r4.getAbsolutePath());
        goto L33
    }

    private static boolean a() {
        if (a == true) goto L10;
        a = true;
        com.yy.hiyo.aab.aop.a.d("applovin-native-crash-reporter");     // Catch: Throwable -> L7
        b = true;     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        t.b("NativeCrashReporter", "Failed to load native crash reporter library", th);
    L10:
        return b;
    }

    private native void disable();

    private native void enable(String r1, int[] r2);

    private static native String symbolicateSource(String r0);
}
