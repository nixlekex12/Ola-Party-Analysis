package com.duowan.sword.utils;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    private static j a;

    public static boolean a(@NonNull String r1, boolean r2) {
        return b(r1, r2, c());
    }

    public static boolean b(@NonNull String r0, boolean r1, @NonNull j r2) {
        return r2.a(r0, r1);
    }

    private static j c() {
        return a;
    }

    public static float d(@NonNull String r1, float r2) {
        return e(r1, r2, c());
    }

    public static float e(@NonNull String r0, float r1, @NonNull j r2) {
        return r2.b(r0, r1);
    }

    public static int f(@NonNull String r1, int r2) {
        return g(r1, r2, c());
    }

    public static int g(@NonNull String r0, int r1, @NonNull j r2) {
        return r2.e(r0, r1);
    }

    public static long h(@NonNull String r1, long r2) {
        return i(r1, r2, c());
    }

    public static long i(@NonNull String r0, long r1, @NonNull j r3) {
        return r3.f(r0, r1);
    }

    public static String j(@NonNull String r1, String r2) {
        return k(r1, r2, c());
    }

    public static String k(@NonNull String r0, String r1, @NonNull j r2) {
        return r2.g(r0, r1);
    }

    public static void l(@NonNull String r1, float r2) {
        m(r1, r2, c());
    }

    public static void m(@NonNull String r0, float r1, @NonNull j r2) {
        r2.i(r0, r1);
    }

    public static void n(@NonNull String r1, int r2) {
        o(r1, r2, c());
    }

    public static void o(@NonNull String r0, int r1, @NonNull j r2) {
        r2.k(r0, r1);
    }

    public static void p(@NonNull String r1, long r2) {
        q(r1, r2, c());
    }

    public static void q(@NonNull String r0, long r1, @NonNull j r3) {
        r3.m(r0, r1);
    }

    public static void r(@NonNull String r1, String r2) {
        s(r1, r2, c());
    }

    public static void s(@NonNull String r0, String r1, @NonNull j r2) {
        r2.o(r0, r1);
    }

    public static void t(@NonNull String r1, boolean r2) {
        u(r1, r2, c());
    }

    public static void u(@NonNull String r0, boolean r1, @NonNull j r2) {
        r2.q(r0, r1);
    }

    public static void v(j r0) {
        a = r0;
    }
}
