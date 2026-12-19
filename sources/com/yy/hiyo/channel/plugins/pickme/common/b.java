package com.yy.hiyo.channel.plugins.pickme.common;

import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private static com.yy.yylite.commonbase.hiido.a a(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d("20032449").p("function_id", r2).p("mode_key", "2");
    }

    private static com.yy.yylite.commonbase.hiido.a b(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", r2);
    }

    private static void c(com.yy.yylite.commonbase.hiido.a r0) {
        i.O(r0);
    }

    public static void d(String r2, long r3) {
        c(a("cancel_love_click").p("room_id", r2).p("love_uid", "" + r3));
    }

    public static void e(String r2, int r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r5 = b("cp_send_gift_click").p("room_id", r2).p("user_type", "" + r3);
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        c(r5.p("select_status", r6));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public static void f(String r2, int r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r5 = b("cp_send_gift_show").p("room_id", r2).p("user_type", "" + r3);
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        c(r5.p("select_status", r6));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public static void g(String r2, int r3, int r4) {
        c(b("instrucitons_click").p("room_id", r2).p("user_type", "" + r4).p("stage_id", "" + r3));
    }

    public static void h(String r2, int r3, int r4) {
        c(b("instrucitons_show").p("room_id", r2).p("user_type", "" + r4).p("stage_id", "" + r3));
    }

    public static void i(String r2, int r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r5 = b("auto_line_up_btn_click").p("room_id", r2);
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        c(r5.p("btn_name", r6).p("stage_id", "" + r3));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public static void j(String r2, int r3, int r4) {
        c(b("line_up_click").p("room_id", r2).p("user_type", "" + r4).p("stage_id", "" + r3));
    }

    public static void k(String r2) {
        c(a("plug_announce_click").p("room_id", r2));
    }

    public static void l(String r2) {
        c(a("plug_enter_click").p("room_id", r2));
    }

    public static void m(String r2) {
        c(a("plug_next_click").p("room_id", r2));
    }

    public static void n(String r2, int r3) {
        c(a("plug_stop_click").p("room_id", r2).p("stage_id", "" + r3));
    }

    public static void o(String r2, long r3) {
        c(a("pub_result_click").p("room_id", r2).p("public_uid", "" + r3));
    }

    public static void p(String r2, long r3) {
        c(a("select_love_click").p("room_id", r2).p("love_uid", "" + r3));
    }

    public static void q(String r2, int r3, int r4) {
        c(b("vip_instrucitons_show").p("room_id", r2).p("stage_id", "" + r3).p("user_type", "" + r4));
    }

    public static void r(String r2, int r3, int r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = b("mic_click").p("room_id", r2).p("stage_id", "" + r3).p("user_type", "" + r4);
        if (r5 == false) goto L5;
        String r7 = "2";
    L6:
        c(r6.p("mic_status", r7));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public static int s(int r1) {
        if (r1 != 1) goto L5;
        return 1;
    L5:
        if (r1 <= 0) goto L8;
        return 2;
    L8:
        return 3;
    }

    public static int t(int r2) {
        if (r2 != 2) goto L7;
        return 1;
    L7:
        if (r2 != 3) goto L10;
        return 2;
    L10:
        if (r2 != 4) goto L13;
        return 3;
    L13:
        if (r2 != 5) goto L15;
        return 4;
    L15:
        return 0;
    }
}
