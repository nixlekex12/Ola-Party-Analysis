package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class d1 {
    private static final List<String> a = null;
    private static volatile SharedPreferences b;
    private static volatile boolean c;

    static {
        a = Arrays.asList(new String[]{"f809867cfc1983b3a1c87a84e66ed953", "lastf809867cfc1983b3a1c87a84e66ed953", "d30d8488bd6d8411f7f55cda6f24cb52", "key_dp_report", "key_deep_link", "Dkey_6343ccsddasgii", "key_last_channel_bg", "key_last_create_party_fill_in_info", "key_last_create_3d_fill_in_info", "key_recommend_screening_info", "hg_zalo_access_token", "hg_zalo_refresh_token", "key_webviewx_config"});
    }

    public d1() {
    }

    private static void a(SharedPreferences.Editor r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        r0.apply();
    }

    public static void b(String r5, String r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if ("".equals(r6) == true) goto L29;
        int r1 = 0;
    L7:
        List<String> r2 = a;
        if (r1 >= r2.size()) goto L13;
        if (r5.contains(r2.get(r1)) == true) goto L11;
        r1 = r1 + 1;
        goto L7
    L11:
        boolean r3 = true;
    L15:
        if (com.yy.base.a.b == false) goto L27;
        if (r3 == false) goto L18;
        return;
    L18:
        if (r5.length() <= 150) goto L20;
    L22:
        com.yy.base.a.c("SettingFlags", "存入SP的String超过150个字符 %s", new Object[]{r5});
        throw new RuntimeException("存入SP的String超过150个字符: " + r5 + ":" + r6);
    L20:
        if (r6.length() > 150) goto L22;
        return;
    L27:
        return;
    L13:
        r3 = false;
        goto L15
    }

    public static void c() {
        if (b == null) goto L6;
        b.edit().commit();
        return;
    }

    public static void d() {
        if ((b instanceof e1) == false) goto L6;
        ((e1) b).u();
        return;
    L6:
        if (b == null) goto L10;
        b.edit().commit();
        return;
    }

    public static boolean e(String r1) {
        f();
        return b.contains(r1);
    }

    public static void f() {
        if (c == false) goto L5;
        return;
    L5:
        if (com.yy.base.b.a() == null) goto L9;
        s(com.yy.base.b.a());
        return;
    }

    public static boolean g(String r1, boolean r2) {
        if (r1 != null) goto L4;
    L8:
        return r2;
    L4:
        if ("".equals(r1) == true) goto L8;
        f();
        return b.getBoolean(r1, r2);
    }

    public static Map<String, ?> h() {
        if (q() == true) goto L6;
        return null;
    L6:
        f();
        return b.getAll();
    }

    public static float i(String r2) {
        if (r2 != null) goto L4;
        return 0.0f;
    L4:
        if ("".equals(r2) == true) goto L10;
        f();
        return b.getFloat(r2, -1.0f);
    L10:
        return 0.0f;
    }

    public static float j(String r1, float r2) {
        if (r1 != null) goto L4;
        return 0.0f;
    L4:
        if ("".equals(r1) == true) goto L10;
        f();
        return b.getFloat(r1, r2);
    L10:
        return 0.0f;
    }

    public static int k(String r2) {
        if (r2 != null) goto L5;
    L9:
        return 0;
    L5:
        if ("".equals(r2) == true) goto L9;
        f();
        return b.getInt(r2, 0);
    }

    public static int l(String r1, int r2) {
        if (r1 != null) goto L4;
    L8:
        return r2;
    L4:
        if ("".equals(r1) == true) goto L8;
        f();
        return b.getInt(r1, r2);
    }

    public static long m(String r3) {
        if (r3 != null) goto L4;
        return 0;
    L4:
        if ("".equals(r3) == true) goto L10;
        f();
        return b.getLong(r3, -1);
    L10:
        return 0;
    }

    public static long n(String r1, long r2) {
        if (r1 != null) goto L4;
        return 0;
    L4:
        if ("".equals(r1) == true) goto L10;
        f();
        return b.getLong(r1, r2);
    L10:
        return 0;
    }

    public static String o(String r2) {
        if (r2 != null) goto L5;
    L9:
        return "";
    L5:
        if ("".equals(r2) == true) goto L9;
        f();
        return b.getString(r2, "");
    }

    public static String p(String r1, String r2) {
        if (r1 != null) goto L4;
    L8:
        return r2;
    L4:
        if ("".equals(r1) == true) goto L8;
        f();
        return b.getString(r1, r2);
    }

    public static boolean q() {
        if (c == true) goto L5;
    L7:
        return false;
    L5:
        if (b == null) goto L7;
        return true;
    }

    @SuppressLint({"CommitPrefEdits"})
    public static int r(String r2) {
        if (r2 != null) goto L5;
        return 0;
    L5:
        if ("".equals(r2) == true) goto L10;
        f();
        int r0 = b.getInt(r2, 0) + 1;
        SharedPreferences.Editor r1 = b.edit();
        r1.putInt(r2, r0);
        a(r1);
        return r0;
    L10:
        return 0;
    }

    public static void s(Context r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (c == false) goto L7;
        return;
    L7:
        monitor-enter(d1.class);
    L15:
        th = move-exception;
        throw th;
    L9:
        if (c == false) goto L12;
        monitor-exit(d1.class);     // Catch: Throwable -> L15
        return;
    L12:
        b = g1.a.e(r4, "75F0ED65DF2431A0DA6BB3D164054C01", 4);     // Catch: Throwable -> L15
        c = true;     // Catch: Throwable -> L15
        monitor-exit(d1.class);     // Catch: Throwable -> L15
    }

    public static void t(String r1) {
        f();
        if (e(r1) == true) goto L5;
        return;
    L5:
        SharedPreferences.Editor r0 = b.edit();
        r0.remove(r1);
        a(r0);
    }

    public static void u(String r1, boolean r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if ("".equals(r1) == false) goto L7;
        return;
    L7:
        if (g(r1, !r2) != r2) goto L9;
        return;
    L9:
        f();
        SharedPreferences.Editor r0 = b.edit();
        r0.putBoolean(r1, r2);
        a(r0);
    }

    public static void v(String r1, float r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if ("".equals(r1) == false) goto L7;
        return;
    L7:
        if (j(r1, r2 - 1.0f) != r2) goto L9;
        return;
    L9:
        f();
        SharedPreferences.Editor r0 = b.edit();
        r0.putFloat(r1, r2);
        a(r0);
    }

    public static void w(String r1, int r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        if ("".equals(r1) == false) goto L7;
        return;
    L7:
        if (l(r1, r2 - 1) != r2) goto L9;
        return;
    L9:
        f();
        SharedPreferences.Editor r0 = b.edit();
        r0.putInt(r1, r2);
        a(r0);
    }

    @SuppressLint({"CommitPrefEdits"})
    public static void x(String r3, long r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if ("".equals(r3) == false) goto L7;
        return;
    L7:
        if (n(r3, r4 - 1) != r4) goto L9;
        return;
    L9:
        f();
        SharedPreferences.Editor r0 = b.edit();
        r0.putLong(r3, r4);
        a(r0);
    }

    public static void y(String r2, String r3) {
        if (r2 == null) goto L14;
        String r0 = "";
        if ("".equals(r2) == true) goto L15;
        if (r3 == null) goto L10;
        r0 = null;
    L10:
        if (p1.k(p(r2, r0), r3) == false) goto L12;
        return;
    L12:
        f();
        b(r2, r3);
        SharedPreferences.Editor r1 = b.edit();
        r1.putString(r2, r3);
        a(r1);
        return;
    L15:
        return;
    }
}
