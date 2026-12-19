package com.yy.hiyo.ktvtool.report;

import com.yy.base.env.l;
import com.yy.hiyo.channel.cbase.channelhiido.f;
import com.yy.hiyo.ktvtool.list.musiclibrary.e;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    public static String a = "1";
    public static String b = "2";
    private static String c = "";
    private static String d = "";
    private static String e = "role_type";

    static {
    }

    public static void A(String r2, String r3) {
        w(c("ktv_model_change_click").p("ktv_model_change_click", r3).p("musci_id", r2).p("ktv_model", r3));
    }

    public static void B(String r2) {
        w(c("musci_list_pg_show").p("musci_list_enter_type", r2));
    }

    public static void C(String r2, String r3) {
        w(c("ktv_start_but_click").p("musci_id", r2).p("ktv_model", r3));
    }

    public static void D() {
        w(c("space_new_music_rank_click"));
    }

    public static void E() {
        w(c("no_song_pop_show"));
    }

    public static void F(String r2) {
        w(c("musci_pg_enter_click").p("music_pg_enter_type", r2));
    }

    public static void G(String r2) {
        if (e.p != 0) goto L5;
        w(c("musci_list_click").p("musci_list_enter_type", r2));
        return;
    L5:
        f.a.W(r2);
    }

    public static void H() {
        w(c("ktv_pause_but_click"));
    }

    public static void I() {
        w(c("find_pg_ranks_click"));
    }

    public static void J() {
        w(c("ranks_pg_show"));
    }

    public static void K() {
        w(c("musci_pg_find_but_click"));
    }

    public static void L(String r2) {
        w(c("find_pg_result_back").p("result_type", r2));
    }

    public static void M() {
        w(c("find_pg_find_click"));
    }

    public static void N() {
        w(c("find_pg_show"));
    }

    public static void O(boolean r1, boolean r2, boolean r3) {
        w(c("set_pg_pause_but_click").p("music_role_type", e(r1, r2, r3)));
    }

    public static void P(boolean r1, boolean r2, boolean r3) {
        w(c("set_pg_change_but_click").p("music_role_type", e(r1, r2, r3)));
    }

    public static void Q() {
        w(c("find_pg_singer_click"));
    }

    public static void R() {
        w(c("singer_pg_show"));
    }

    public static void S() {
    }

    public static void T(String r2, String r3) {
        w(c("musci_pg_show").p("music_pg_enter_type", r2).p("music_pg_type", r3));
    }

    public static void U(String r2) {
        if (e.p != 0) goto L5;
        w(c("musci_list_del_but_click").p("musci_del_type", r2));
        return;
    L5:
        f.a.C0(r2);
    }

    public static void V() {
        w(c("musci_list_top_but_click"));
    }

    public static void W() {
        w(c("space_music_tab_expose"));
    }

    public static void X() {
        w(c("space_music_rank_click"));
    }

    public static void Y() {
        w(c("upload_pg_but_click"));
    }

    public static void Z(String r2) {
        w(c("upload_enter_click").p("upload_enter_type", r2));
    }

    public static void a() {
        d = "";
    }

    public static void a0() {
        w(c("upload_pg_show"));
    }

    public static void b() {
        c = "";
    }

    public static void b0() {
        w(c("upload_succ_pop_show"));
    }

    private static com.yy.yylite.commonbase.hiido.a c(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r2).p("room_id", c).p("gid", d).p("mode_key", String.valueOf(2));
    }

    public static void c0(boolean r2, boolean r3, boolean r4) {
        w(d("close_video_but_click").p(e, e(r2, r3, r4)));
    }

    private static com.yy.yylite.commonbase.hiido.a d(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d("20033151").p("function_id", r2).p("room_id", c).p("gid", d).p("mode_key", String.valueOf(2));
    }

    public static void d0(boolean r2, boolean r3, boolean r4) {
        w(d("open_video_but_show").p(e, e(r2, r3, r4)));
    }

    private static String e(boolean r0, boolean r1, boolean r2) {
        if (r0 == false) goto L8;
        if (r1 == false) goto L6;
        return "5";
    L6:
        return "1";
    L8:
        if (r1 == false) goto L11;
        return "2";
    L11:
        if (r2 == false) goto L14;
        return "3";
    L14:
        return "4";
    }

    public static void e0(boolean r2, boolean r3, boolean r4) {
        w(d("open_video_but_click").p(e, e(r2, r3, r4)));
    }

    public static void f(int r2) {
        w(c("find_tips_content_click").p("find_tips_content_type", String.valueOf(r2)));
    }

    public static void f0() {
        w(d("video_per_pop_no_click"));
    }

    public static void g() {
        w(d("add_mv_click"));
    }

    public static void g0() {
        w(d("video_per_pop_show"));
    }

    public static void h(String r2) {
        w(d("KTV_works_click").p("KTV_works_source", r2));
    }

    public static void h0() {
        w(d("video_per_pop_ok_click"));
    }

    public static void i() {
        w(d("MV_share_pop_up_add_mv_click"));
    }

    public static void i0(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = c("ktv_voice_but_click").p("room_id", r2);
        if (l.v0() == false) goto L5;
        String r0 = "1";
    L6:
        w(r3.p("mode_key", r0));
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public static void j() {
        w(d("playaudio_button_click"));
    }

    public static void j0(String r0) {
        d = r0;
    }

    public static void k() {
        w(d("MV_share_pop_up_share_click"));
    }

    public static void k0(String r0) {
        c = r0;
    }

    public static void l() {
        w(d("MV_share_pop_up_show"));
    }

    public static void m(boolean r3, boolean r4, String r5) {
        w(d("MV_share_panel_click").p(e, e(r3, true, r4)).p("button_type", r5));
    }

    public static void n(boolean r3, boolean r4) {
        w(d("MV_share_panel_show").p(e, e(r3, true, r4)));
    }

    public static void o(String r2) {
        w(c("ktv_change_but_click").p("change_music_type", r2));
    }

    public static void p() {
        w(c("musci_pg_his_click"));
    }

    public static void q() {
        w(c("musci_pg_lib_click"));
    }

    public static void r(String r2, String r3) {
        w(c("ktv_ready_pop_sing_click").p("start_time", r2).p("end_time", r3));
    }

    public static void s(String r2, String r3, String r4, String r5) {
        if (e.p != 0) goto L5;
        w(c("musci_pg_mus_click").p("music_id", r2).p("music_pg_type", r3).p("result_type", r4).p("music_fail_reason", r5));
        return;
    L5:
        f.a.z(r2, r3, r4, r5);
    }

    public static void t() {
        w(c("no_song_pop_close_click").p("user_role", String.valueOf(15)));
    }

    public static void u(boolean r1, boolean r2, boolean r3) {
        w(c("musci_result_pg_pop_show").p("music_role_type", e(r1, r2, r3)));
    }

    public static void v(boolean r1, boolean r2, boolean r3) {
        w(c("musci_result_pg_show").p("music_role_type", e(r1, r2, r3)));
    }

    private static void w(com.yy.yylite.commonbase.hiido.a r0) {
        i.O(r0);
    }

    public static void x() {
        w(c("ktv_ready_pop_show"));
    }

    public static void y(boolean r1, boolean r2, boolean r3) {
        w(c("ktv_headphone_in").p("music_role_type", e(r1, r2, r3)));
    }

    public static void z() {
        w(c("ktv_his_find_click"));
    }
}
