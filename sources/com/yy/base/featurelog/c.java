package com.yy.base.featurelog;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static void a(String r2) {
        e(r2, "google", -1);
    }

    public static void b(String r1, int r2) {
        e(r1, "google", r2);
    }

    public static void c(String r2) {
        e(r2, "guest", -1);
    }

    public static void d(String r1, int r2) {
        e(r1, "guest", r2);
    }

    private static void e(String r2, String r3, int r4) {
        BDA$BDABuilder.b().e("login").c(r3, r2).d(r4).a();
    }

    public static void f(String r2) {
        e(r2, "facebook", -1);
    }

    public static void g(String r1, int r2) {
        e(r1, "facebook", r2);
    }

    public static void h(String r2) {
        e(r2, "phone", -1);
    }

    public static void i(String r1, int r2) {
        e(r1, "phone", r2);
    }

    private static void j(String r2, String r3, int r4) {
        BDA$BDABuilder.b().e("profile").c(r3, r2).d(r4).a();
    }

    public static void k(String r2) {
        j(r2, "add_avatar", -1);
    }

    public static void l(String r2) {
        j(r2, "edit_avatar", -1);
    }

    public static void m(String r2) {
        j(r2, "modify_profile", -1);
    }
}
