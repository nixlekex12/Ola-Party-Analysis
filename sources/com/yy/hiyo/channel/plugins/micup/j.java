package com.yy.hiyo.channel.plugins.micup;

/* JADX INFO: loaded from: classes7.dex */
public class j {
    private static com.yy.yylite.commonbase.hiido.a a(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d("20031129").p("function_id", r2).p("mode_key", String.valueOf(2));
    }

    private static void b(com.yy.yylite.commonbase.hiido.a r0) {
        com.yy.yylite.commonbase.hiido.i.O(r0);
    }

    public static void c(String r2, String r3, long r4, long r6, int r8) {
        b(a("mu_disti_pg_show").p("room_id", r2).p("music_id", r3).p("begin_time", "" + r4).p("end_time", "" + r6).p("role_type", "" + r8));
    }

    public static void d(String r2) {
        b(a("game_time_show").p("room_id", r2));
    }

    public static void e(String r2, int r3, String r4) {
        b(a("mu_get_but_click").p("room_id", r2).p("result_type", "" + r3).p("music_id", r4));
    }

    public static void f(String r2) {
        b(a("more_but_click").p("room_id", r2));
    }

    public static void g(String r2) {
        b(a("mu_set_pg_back_click").p("room_id", r2));
    }

    public static void h(String r2) {
        b(a("mu_set_pg_close_click").p("room_id", r2));
    }

    public static void i(String r2, long r3) {
        b(a("mu_set_pg_mu_but_click").p("room_id", r2).p("mu_but_type", "" + r3));
    }

    public static void j(String r2, int r3) {
        b(a("mu_set_pg_show").p("room_id", r2).p("mu_set_enter", "" + r3));
    }

    public static void k(String r2) {
        b(a("next_song_show").p("room_id", r2));
    }

    public static void l(String r2, String r3) {
        b(a("no_get_show").p("room_id", r2).p("music_id", r3));
    }

    public static void m(String r2, String r3) {
        b(a("other_get_show").p("room_id", r2).p("music_id", r3));
    }

    public static void n(String r2) {
        b(a("mu_out_pg_show").p("room_id", r2));
    }

    public static void o(String r2) {
        b(a("play_again_but_click").p("room_id", r2));
    }

    public static void p(String r2, int r3) {
        b(a("mu_result_pg_close").p("room_id", r2).p("role_type", "" + r3));
    }

    public static void q(String r2, int r3) {
        b(a("mu_result_pg_show").p("room_id", r2).p("role_type", "" + r3));
    }

    public static void r(String r2, String r3) {
        b(a("self_get_show").p("room_id", r2).p("music_id", r3));
    }

    public static void s(String r2, int r3, int r4) {
        b(a("app_but_click").p("room_id", r2).p("role_type", "" + r3).p("app_type", "" + r4));
    }

    public static void t(String r2) {
        b(a("share_but_click").p("room_id", r2));
    }

    public static void u(String r2) {
        b(a("share_pop_close").p("room_id", r2));
    }

    public static void v(String r2) {
        b(a("share_pop_show").p("room_id", r2));
    }

    public static void w(String r2, String r3, int r4) {
        b(a("mu_fail_pg_show").p("room_id", r2).p("music_id", r3).p("role_type", "" + r4));
    }

    public static void x(String r2, String r3) {
        b(a("mu_submit_but_click").p("room_id", r2).p("music_id", r3));
    }

    public static void y(String r2, String r3, int r4) {
        b(a("mu_succ_pg_show").p("room_id", r2).p("music_id", r3).p("role_type", "" + r4));
    }
}
