package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static boolean a = false;
    private static int b = -1;
    private static final Pattern c = null;

    static {
        c = Pattern.compile("^0-([\\d]+)$");
    }

    public static String a() {
        return b("ro.build.version.emui");
    }

    public static boolean a(String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        r1 = a();
    L6:
        if (TextUtils.isEmpty(r1) == true) goto L12;
        if (r1.toLowerCase(Locale.getDefault()).startsWith("emotionui") == false) goto L12;
        return true;
    L12:
        return b();
    }

    private static String b(String r4) {
        String r0 = null;
        BufferedReader r1 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + r4).getInputStream()), Segment.SHARE_MINIMUM);     // Catch: Throwable -> L7
        r0 = r1.readLine();     // Catch: Throwable -> L10
        r1.close();     // Catch: Throwable -> L10
        k.a(r1);
        return r0;
    L8:
        k.a(r1);
        return r0;
    L7:
        r1 = null;
        goto L8
    }

    public static boolean b() {
        String r1 = Build.BRAND;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r1) == false) goto L7;
    L8:
        String r2 = Build.MANUFACTURER;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r2) == true) goto L17;
        if (r2.toLowerCase(Locale.getDefault()).startsWith("huawei") == false) goto L18;
    L12:
        return true;
    L18:
        return false;
    L17:
        return false;
    L7:
        if (r1.toLowerCase(Locale.getDefault()).startsWith("huawei") == true) goto L12;
    L19:
        return false;
    }

    private static int c(String r3) {
        BufferedReader r0 = null;
        BufferedReader r4 = new BufferedReader(new InputStreamReader(new FileInputStream(r3)));     // Catch: Throwable -> L11
        String r1 = r4.readLine();     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        int r2 = d(r1);     // Catch: Throwable -> L10
        r4.close();     // Catch: IOException -> L16
    L8:
        return r2;
    L9:
        r4.close();     // Catch: IOException -> L17
    L24:
        return -1;
    L10:
        r0 = r4;
    L12:
        if (r0 == null) goto L27;
        r0.close();     // Catch: IOException -> L17
        goto L24
    L27:
        return -1;
    L28:
        return -1;
    }

    public static boolean c() {
        if (a == true) goto L9;
        Class.forName("miui.os.Build");     // Catch: Exception -> L7
        com.apm.insight.k.e.a = true;     // Catch: Exception -> L7
        a = true;     // Catch: Exception -> L7
        return true;
    L7:
        a = true;
    L9:
        return com.apm.insight.k.e.a;
    }

    private static int d(String r1) {
        Matcher r2 = c.matcher(r1);
        if (r2.matches() == true) goto L10;
    L7:
        return -1;
    L10:
        return Integer.parseInt(r2.group(1)) + 1;
    }

    public static boolean d() {
        if (Build.DISPLAY.contains("Flyme") == false) goto L5;
    L8:
        return true;
    L5:
        if (Build.USER.equals("flyme") == true) goto L8;
        return false;
    }

    public static int e() {
        int r0 = b;
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        int r1 = c("/sys/devices/system/cpu/possible");
        if (r1 > 0) goto L8;
        r1 = c("/sys/devices/system/cpu/present");
    L8:
        if (r1 > 0) goto L10;
        r1 = e("/sys/devices/system/cpu/");
    L10:
        if (r1 > 0) goto L12;
        r1 = Runtime.getRuntime().availableProcessors();
    L12:
        if (r1 > 0) goto L14;
        r1 = 1;
    L14:
        b = r1;
        return r1;
    }

    private static int e(String r1) {
        File[] r2 = new File(r1).listFiles(new AnonymousClass1());     // Catch: Throwable -> L10
        if (r2 != null) goto L5;
        return -1;
    L5:
        if (r2.length <= 0) goto L13;
        return r2.length;
    L13:
        return -1;
    L14:
        return -1;
    }
}
