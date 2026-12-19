package com.yy.hiyo.wallet.pay.stats;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.pay.b;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public static void A() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "ths_pop_faq_but_click"));
    }

    public static void B() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "ths_pop_blank_click"));
    }

    public static void C() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "ths_pop_show"));
    }

    private static int D(int r1) {
        if (r1 >= 1) goto L5;
    L6:
        return 9;
    L5:
        if (r1 > 4) goto L6;
        return r1;
    }

    public static void E(long r3, String r5) {
        m.o();
        com.yy.yylite.commonbase.hiido.a r4 = b("20028823").p("function_id", "wall_act_click").p("active_id", "" + r3).p("act_url", r5);
        if (l.v0() == false) goto L5;
        String r6 = "1";
    L6:
        i.O(r4.p("mode_key", r6));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public static void F(long r3, String r5) {
        m.o();
        com.yy.yylite.commonbase.hiido.a r4 = b("20028823").p("function_id", "wall_act_show").p("act_url", r5).p("active_id", "" + r3);
        if (l.v0() == false) goto L5;
        String r6 = "1";
    L6:
        i.O(r4.p("mode_key", r6));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public static void a(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "bill_click").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    private static com.yy.yylite.commonbase.hiido.a b(String r1) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r1);
    }

    private static String c() {
        return "3";
    }

    public static void d() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "gift_panel_fqa_click");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void e(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_empty").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void f(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_net_error_show").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void g(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_pop_close").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void h(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_pop_show").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void i(String r3, int r4, ProductItemInfo r5) {
        int r6 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_show").p("gid", r3).p("page_type", c()).p("enter_type", String.valueOf(r6)).p("goods_id", r5.getProductId()).p("goods_price", String.valueOf(r5.getSrcAmount())));
    }

    public static void j(String r3, int r4, long r5) {
        int r6 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "gp_pay_dialog").p("gid", r3).p("page_type", c()).p("enter_type", String.valueOf(r6)).p("dialog_show_time", String.valueOf(r5)));
    }

    public static void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "other_pop_blank_click"));
    }

    public static void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "other_pop_show"));
    }

    public static void m() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "other_pop_submit_but_click"));
    }

    public static void n(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_page_close").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void o(String r3, int r4, int r5, boolean r6) {
        int r7 = D(r4);
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "goods_page_show").p("gid", r3).p("page_type", c()).p("enter_type", String.valueOf(r7));
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r8.p("is_native", r9);
        if (r7 != 4) goto L9;
        r10.p("gold_lack_doc_type", String.valueOf(r5));
    L9:
        i.O(r10);
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public static void p(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "agreement_click").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void q(String r3, int r4) {
        int r5 = D(r4);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "problem_click").p("gid", r3).p("enter_type", String.valueOf(r5)));
    }

    public static void r(int r2, String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("que_type", String.valueOf(r2)).p("function_id", "que_pop_que_but_click");
        if (TextUtils.isEmpty(r3) == true) goto L5;
        r4.p(RemoteMessageConst.FROM, r3);
    L5:
        i.O(r4);
    }

    public static void s() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "que_pop_blank_click"));
    }

    public static void t() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "que_pop_show"));
    }

    public static void u(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "recharge_entrance_click").p("new_recharge_from", "" + r3));
    }

    public static void v(String r3, int r4, String r5, ProductItemInfo r6, int r7) {
        int r8 = D(r4);
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "recharge_click").p("gid", r3).p("enter_type", String.valueOf(r8)).p("room_id", r5);
        Object r10 = "";
        if (r6 == null) goto L5;
        String r0 = r6.getProductId();
    L6:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("goods_id", r0);
        if (r6 == null) goto L9;
        r10 = Double.valueOf(r6.getSrcAmount());
    L9:
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("goods_price", String.valueOf(r10));
        if (r8 != 4) goto L12;
        r12.p("gold_lack_doc_type", String.valueOf(r7));
    L12:
        i.O(r12);
        return;
    L5:
        r0 = "";
        goto L6
    }

    public static void w(String r3, int r4, long r5, boolean r7, boolean r8) {
        int r6 = D(r4);
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "show_dialog_data").p("gid", r3).p("page_type", c()).p("enter_type", String.valueOf(r6)).p("show_time", String.valueOf(r5));
        String r10 = "1";
        if (r7 == false) goto L5;
        String r11 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r12 = r9.p("from_cache", r11);
        if (r8 == true) goto L10;
        r10 = "0";
    L10:
        i.O(r12.p("is_success", r10));
        return;
    L5:
        r11 = "0";
        goto L6
    }

    public static void x(String r5, int r6, String r7, ProductItemInfo r8, int r9, int r10, String r11) {
        int r12 = D(r6);
        if (r9 != 1) goto L5;
        int r1 = 1;
    L7:
        if (r9 <= 20000) goto L18;
        if (r9 >= 21000) goto L18;
        r9 = r9 - 20000;
        int r2 = r9 / 100;
        if (r2 != 3) goto L13;
        r9 = 3;
    L34:
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "recharge_result").p("gid", r5).p("enter_type", String.valueOf(r12)).p("room_id", r7).p("order_id", r11);
        Object r14 = "";
        if (r8 == null) goto L37;
        String r15 = r8.getProductId();
    L38:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("goods_id", r15);
        if (r8 == null) goto L41;
        r14 = Double.valueOf(r8.getSrcAmount());
    L41:
        com.yy.yylite.commonbase.hiido.a r17 = r16.p("goods_price", String.valueOf(r14)).p("if_buy_success", String.valueOf(r1));
        if (r1 == 1) goto L45;
        r17.p("error_code", String.valueOf(r9));
    L45:
        if (r12 != 4) goto L47;
        r17.p("gold_lack_doc_type", String.valueOf(r10));
    L47:
        i.O(r17);
        return;
    L37:
        r15 = "";
        goto L38
    L13:
        if (r2 != 6) goto L15;
        r9 = 6;
        goto L34
    L15:
        if (r2 != 1) goto L34;
        r9 = 1;
    L18:
        if (r9 != 10010) goto L21;
        r9 = 12;
        goto L34
    L21:
        if (b.a(r9) == false) goto L24;
        r9 = 11;
        goto L34
    L24:
        if (r9 != 10008) goto L27;
        r9 = 9;
        goto L34
    L27:
        if (r9 != 40982) goto L30;
        r9 = 13;
        goto L34
    L30:
        if (r9 <= 40000) goto L34;
        if (r9 >= 49000) goto L34;
        r9 = 10;
        goto L34
    L5:
        r1 = 0;
        goto L7
    }

    public static void y() {
        i.O(b("20028699").p("function_id", "succ_no_dia_pop_check_but_click"));
    }

    public static void z(String r2) {
        i.O(b("20028699").p("function_id", r2));
    }
}
