package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class t {
    private static final CharSequence a = null;
    private static final CharSequence b = null;
    private static final CharSequence c = null;

    static {
        a = "sony";
        b = "amigo";
        c = "funtouch";
    }

    public static String a() {
        if (d.c() == false) goto L7;
        return j();
    L7:
        if (d.d() == false) goto L11;
        return l();
    L11:
        if (m() == true) goto L13;
        String r0 = k();
        if (TextUtils.isEmpty(r0) == true) goto L18;
        return r0;
    L18:
        if (e() == false) goto L22;
        return d();
    L22:
        if (f() == false) goto L26;
        return g();
    L26:
        if (c() == true) goto L28;
        String r1 = h();
        if (TextUtils.isEmpty(r1) == true) goto L33;
        return r1;
    L33:
        return Build.DISPLAY;
    L28:
        return b();
    L13:
        return n();
    }

    private static String a(String r5) {
        String r0 = "";
        BufferedReader r1 = null;
        Process r6 = Runtime.getRuntime().exec("getprop " + r5);     // Catch: Throwable -> L10
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r6.getInputStream()), Segment.SHARE_MINIMUM);     // Catch: Throwable -> L10
        r0 = r2.readLine();     // Catch: Throwable -> L7
        r6.destroy();     // Catch: Throwable -> L7
        k.a(r2);
        return r0;
    L7:
        r1 = r2;
    L8:
        k.a(r1);
        return r0;
    }

    public static String b() {
        return a("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean c() {
        String r0 = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        String r1 = r0.toLowerCase(Locale.getDefault());
        if (r1.contains("360") == false) goto L8;
    L9:
        return true;
    L8:
        if (r1.contains("qiku") == true) goto L9;
        return false;
    }

    public static String d() {
        return a("ro.vivo.os.build.display.id") + "_" + a("ro.vivo.product.version");
    }

    public static boolean e() {
        String r0 = a("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        return false;
    L5:
        if (r0.toLowerCase(Locale.getDefault()).contains(c) == false) goto L7;
        return true;
    }

    public static boolean f() {
        String r0 = Build.DISPLAY;
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L7:
        return false;
    L5:
        if (r0.toLowerCase(Locale.getDefault()).contains(b) == false) goto L7;
        return true;
    }

    public static String g() {
        return Build.DISPLAY + "_" + a("ro.gn.sv.version");
    }

    public static String h() {
        if (i() == true) goto L5;
        return "";
    L5:
        return "eui_" + a("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean i() {
        return !TextUtils.isEmpty(a("ro.letv.release.version"));
    }

    public static String j() {
        if (d.c() == true) goto L5;
        return "";
    L5:
        return "miui_" + a("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String k() {
        String r0 = d.a();
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.toLowerCase(Locale.getDefault()).contains("emotionui") == true) goto L7;
        return "";
    L7:
        return r0 + "_" + Build.DISPLAY;
    }

    public static String l() {
        String r0 = Build.DISPLAY;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (r0.toLowerCase(Locale.getDefault()).contains("flyme") == false) goto L9;
        return r0;
    L9:
        return "";
    }

    public static boolean m() {
        String r0 = Build.MANUFACTURER;
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return false;
    L5:
        return r0.toLowerCase(Locale.getDefault()).contains("oppo");
    }

    public static String n() {
        if (m() == true) goto L5;
        return "";
    L5:
        return "coloros_" + a("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }
}
