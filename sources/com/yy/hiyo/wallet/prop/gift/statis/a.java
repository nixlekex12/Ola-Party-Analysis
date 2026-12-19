package com.yy.hiyo.wallet.prop.gift.statis;

import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import net.ihago.money.api.itemguide.GuideNotifyUri;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public static String a;
    public static String b;
    private static long c;
    private static final long d = 0;
    private static InterfaceC2522a e;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.prop.gift.statis.a$a, reason: collision with other inner class name */
    public interface InterfaceC2522a {
        String a(String r1);

        int b(String r1);

        boolean c(String r1);
    }

    static {
        d = d1.n("report_af_click_gift_interval", 10000);
    }

    public static void A(String r2, String r3) {
        i.O(p("20028823").p("prop_id", r2).p("countdown_content", r3).p("function_id", "top_tab_click"));
    }

    public static void A0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "bless_pop_show").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void B(String r3, String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_list_show").p("room_id", a).p("gid", b).p("tabid", r4).p("list_content", r3));
    }

    public static void B0(String r2, int r3, String r4, int r5, int r6, int r7, int r8, int r9, boolean r10, int r11, int r12, int r13, String r14) {
        if (r7 != 2) goto L5;
        String r15 = "combe_click";
    L6:
        com.yy.yylite.commonbase.hiido.a r16 = p("60131032").p("function_id", r15).p("room_id", r2).p("game_id", r4);
        if (r10 == false) goto L9;
        String r17 = "1";
    L10:
        com.yy.yylite.commonbase.hiido.a r18 = r16.p("user_status", r17).p("prop_id", "" + r6).p("new_consume_from", "" + r9).p("click_status", "" + r8).p("plugin_type", "" + r3).p("currency_type", "" + r5).p("activity_id", "" + r14);
        if (r11 <= (-1)) goto L15;
        if (r12 <= (-1)) goto L15;
        if (r13 <= (-1)) goto L15;
        r18.p("prop_tab", "" + (r11 + 1));
        r18.p("prop_page", "" + (r12 + 1));
        r18.p("prop_rank", "" + (r13 + 1));
    L15:
        i.O(r18);
        return;
    L9:
        r17 = "2";
        goto L10
    L5:
        r15 = "interact_panel_prop_give_click";
        goto L6
    }

    public static void C(String r3, long r4, String r6) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        com.yy.yylite.commonbase.hiido.a r5 = p("20028823").p("function_id", "gift_panel_left_act_click").p("room_id", r3).p("active_id", "" + r4).p("act_url", r6);
        if (l.v0() == false) goto L8;
        String r7 = "1";
    L9:
        i.O(r5.p("mode_key", r7));
        return;
    L8:
        r7 = "2";
        goto L9
    }

    public static void C0(InterfaceC2522a r0) {
        e = r0;
    }

    public static void D(String r3, long r4, String r6) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        com.yy.yylite.commonbase.hiido.a r5 = p("20028823").p("function_id", "gift_panel_left_act_show").p("room_id", r3).p("active_id", "" + r4).p("act_url", r6);
        if (l.v0() == false) goto L8;
        String r7 = "1";
    L9:
        i.O(r5.p("mode_key", r7));
        return;
    L8:
        r7 = "2";
        goto L9
    }

    public static void D0(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_panel_diy_show").p("gift_id", "" + r3));
    }

    public static void E(String r3, long r4, String r6) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        com.yy.yylite.commonbase.hiido.a r5 = p("20028823").p("function_id", "gift_panel_act_click").p("room_id", r3).p("act_url", r6).p("active_id", "" + r4);
        if (l.v0() == false) goto L8;
        String r7 = "1";
    L9:
        i.O(r5.p("mode_key", r7));
        return;
    L8:
        r7 = "2";
        goto L9
    }

    public static void E0(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "crystal_guide_show").p("game_id", r3));
    }

    public static void F(String r3, long r4, String r6) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        com.yy.yylite.commonbase.hiido.a r5 = p("20028823").p("function_id", "gift_panel_act_show").p("room_id", r3).p("act_url", r6).p("active_id", "" + r4);
        if (l.v0() == false) goto L8;
        String r7 = "1";
    L9:
        i.O(r5.p("mode_key", r7));
        return;
    L8:
        r7 = "2";
        goto L9
    }

    public static void F0(String r8) {
        com.yy.yylite.commonbase.hiido.a r1 = p("20032603");
        String r3 = "1";
        if (l.v0() == false) goto L5;
        String r2 = "1";
    L6:
        i.O(r1.p("mode_key", r2).p("room_id", r8).p("function_id", "rule_but_click"));
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == true) goto L10;
        r3 = "2";
    L10:
        i.O(r0.p("mode_key", r3).p("room_id", r8).p("function_id", "rule_pg_show"));
        return;
    L5:
        r2 = "2";
        goto L6
    }

    public static void G() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "bag_panel_recharge_entry_click"));
    }

    public static void H(String r3, int r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_panel_show").p("room_id", r3).p("gift_panel_enter_type", "" + r4).p("if_first_rech", String.valueOf(r5 ? 1 : 0));
        if (l.v0() == false) goto L5;
        String r7 = "1";
    L6:
        i.O(r6.p("mode_key", r7).p("gid", q(r3)));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public static void I(String r3, String r4, boolean r5, boolean r6, String r7) {
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "prop_panel_pg_show").p("room_id", r3).p("game_id", r4);
        if (r6 == false) goto L5;
        r7 = "bag";
    L5:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("tab_type", r7);
        if (r5 == false) goto L8;
        String r10 = "1";
    L9:
        i.O(r9.p("user_status", r10));
        return;
    L8:
        r10 = "2";
        goto L9
    }

    public static void J(boolean r2, String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131029");
        if (r2 == false) goto L5;
        r3 = "bag";
    L5:
        i.O(r0.p("tab_type", r3).p("function_id", "prop_panel_switch_page_click"));
    }

    public static void K(int r3, String r4, String r5, int r6, String r7, int r8) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_list_slide").p("gift_id", "" + r6).p("row_id", "" + r3).p("room_id", r4).p("gid", r5).p("tabid", r7).p("location_id", "" + r8));
    }

    public static void L(@Nullable String r2) {
        i.O(p("20028823").p("tag_name", r2).p("room_id", a).p("function_id", "top_tab_click"));
    }

    public static void M() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("gift_panel_account_click"));
    }

    public static void N() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("gift_panel_group_entry_click"));
    }

    public static void O() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("gift_panel_group_change_click"));
    }

    public static void P() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("gift_panel_send_click"));
    }

    public static String Q(String r1) {
        InterfaceC2522a r0 = e;
        if (r0 != null) goto L5;
        return "0";
    L5:
        if (r0.c(r1) == false) goto L7;
        return "1";
    L7:
        return "2";
    }

    public static void R(String r3, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gold_lack_show").p("room_id", r3).p("gift_panel_enter_type", "" + r4).p("gift_uid", String.valueOf(r5));
        if (l.v0() == false) goto L5;
        String r7 = "1";
    L6:
        i.O(r6.p("mode_key", r7));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public static void S(int r3, String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20028823");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("gid", q(r4)).p("gift_panel_enter_type", "" + r3).p("function_id", "cont_gift_but_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void T(String r3, int r4, String r5, int r6, int r7, int r8, boolean r9, int r10, int r11, int r12, String r13) {
        com.yy.yylite.commonbase.hiido.a r14 = p("60131032").p("function_id", "combo_pg_show").p("room_id", r3).p("game_id", r5);
        if (r9 == false) goto L5;
        String r15 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r16 = r14.p("user_status", r15).p("prop_id", "" + r7).p("new_consume_from", "" + r8).p("plugin_type", "" + r4).p("currency_type", "" + r6).p("activity_id", "" + r13);
        if (r10 <= (-1)) goto L11;
        if (r11 <= (-1)) goto L11;
        if (r12 <= (-1)) goto L11;
        r16.p("prop_tab", "" + (r10 + 1));
        r16.p("prop_page", "" + (r11 + 1));
        r16.p("prop_rank", "" + (r12 + 1));
    L11:
        i.O(r16);
        return;
    L5:
        r15 = "2";
        goto L6
    }

    public static void U(long r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_mic_gift_click").p("gift_id", r3 + "").p("room_id", a).p("gid", b));
    }

    public static void V(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "scr_get_dia_over_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void W(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "scr_get_dia_list_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void X(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "scr_get_dia_succ_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void Y(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "new_guide_send_click").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void Z(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "new_guide_show").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void a() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ad_coin_accout_click").p("room_id", a).p("gid", b));
    }

    public static void a0(String r3, int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "bless_pop_send_click").p("amount", String.valueOf(r4)).p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void b() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("watch_buttom_click").p("room_id", a));
    }

    public static void b0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "scr_get_dia_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void c() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("watch_pop_buttom_click").p("room_id", a));
    }

    public static void c0(String r8, String r9, int r10, boolean r11) {
        if (r10 != GuideNotifyUri.UriGuideReceivePropShareNotify.getValue()) goto L5;
    L10:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("60131163").p("uid", com.yy.appbase.account.b.n() + "").p("function_id", "prop_dis_state_bubble_click").p("trigger_interface", r9);
        if (r11 == false) goto L13;
        String r13 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r14 = r12.p("act_source", r13);
    L15:
        i.O(r14.p("radio_model", Q(r8)).p("game_id", q(r8)));
        return;
    L13:
        r13 = "2";
        goto L14
    L5:
        if (r10 == GuideNotifyUri.UriGuideCrystalShareNotify.getValue()) goto L10;
        if (r10 != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L17;
        r14 = com.yy.yylite.commonbase.hiido.a.o().d("60131163").p("uid", com.yy.appbase.account.b.n() + "").p("function_id", "crystal_descript_pop_window_click");
        goto L15
    }

    public static void d() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("watch_pop_show").p("room_id", a));
    }

    public static void d0(String r8, String r9, int r10, boolean r11) {
        if (r10 != GuideNotifyUri.UriGuideReceivePropShareNotify.getValue()) goto L5;
    L10:
        com.yy.yylite.commonbase.hiido.a r12 = com.yy.yylite.commonbase.hiido.a.o().d("60131163").p("uid", com.yy.appbase.account.b.n() + "").p("function_id", "prop_dis_state_bubble_pg_show").p("trigger_interface", r9);
        if (r11 == false) goto L13;
        String r13 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r14 = r12.p("act_source", r13);
    L15:
        i.O(r14.p("radio_model", Q(r8)).p("game_id", q(r8)));
        return;
    L13:
        r13 = "2";
        goto L14
    L5:
        if (r10 == GuideNotifyUri.UriGuideCrystalShareNotify.getValue()) goto L10;
        if (r10 != GuideNotifyUri.UriGuideCrystalNotify.getValue()) goto L17;
        r14 = com.yy.yylite.commonbase.hiido.a.o().d("60131163").p("uid", com.yy.appbase.account.b.n() + "").p("function_id", "crystal_descript_pop_window_pg_show");
        goto L15
    }

    public static void e(String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131163").p("uid", com.yy.appbase.account.b.n() + "").p("function_id", "select_all_mic_buttom").p("mic_buttom_click", r5).p("radio_model", Q(r4)).p("game_id", q(r4)));
    }

    public static void e0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "packet_enter_click").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static com.yy.yylite.commonbase.hiido.a f(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r7, com.yy.yylite.commonbase.hiido.a r8) {
        StringBuilder r0 = new StringBuilder();
        StringBuilder r1 = new StringBuilder();
        if (r7 == null) goto L18;
        int r2 = r7.size();
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L17;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r4 = r7.get(r3);
        if (r4 == null) goto L14;
        r0.append(r4.p());
        int r5 = 1;
        if (r4.e() == 1) goto L12;
        r5 = 2;
    L12:
        r1.append(r5);
    L14:
        if (r3 >= (r2 - 1)) goto L16;
        r0.append("#");
        r1.append("#");
    L16:
        r3 = r3 + 1;
        goto L5
    L17:
        String r9 = r0.toString();
        String r6 = r1.toString();
    L20:
        return r8.p("recipient_uid", r9).p("recipient_type", r6);
    L18:
        r9 = "0";
        r6 = "2";
        goto L20
    }

    public static void f0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "bless_exp_click").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void g(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "diy_preview_click").p("gift_id", "" + r3));
    }

    public static void g0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "bless_exp_show").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void h(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "diygif_panel_random_click").p("gift_id", "" + r3));
    }

    public static void h0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "get_packet_no_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void i(long r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "diygif_panel_send_click").p("accessory_id", "" + r3));
    }

    public static void i0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "get_packet_click"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void j(String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "crystal_guide_click").p("game_id", r3));
    }

    public static void j0(int r3, String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r4).p("amount", String.valueOf(r3)).p("function_id", "get_packet_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void k() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("scene_type", "1").p("function_id", "new_user_guide_send_gift_btn_click"));
    }

    public static void k0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "dia_no_but_click"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void l() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "gift_bar_icon_click"));
    }

    public static void l0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "dia_no_pop_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void m() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "gift_bubble_show"));
    }

    public static void m0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "packet_expire_pop_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void n(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "gift_btn_click").p("entry_type", String.valueOf(r3)));
    }

    public static void n0(int r3, String r4) {
        if (r3 != 1) goto L6;
        String r5 = "scr_get_dia_over_click";
    L15:
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L18;
        String r1 = "1";
    L19:
        i.O(r0.p("mode_key", r1).p("room_id", r4).p("function_id", r5));
        return;
    L18:
        r1 = "2";
        goto L19
    L6:
        if (r3 != 2) goto L9;
        r5 = "scr_get_dia_succ_click";
        goto L15
    L9:
        if (r3 != 3) goto L12;
        r5 = "scr_get_dia_click";
        goto L15
    L12:
        if (r3 != 4) goto L14;
        r5 = "scr_get_dia_list_click";
        goto L15
    L14:
        r5 = "";
        goto L15
    }

    public static void o(String r3, int r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_button_click").p("room_id", r3);
        String r1 = "1";
        if (r5 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("if_reach", r6).p("gift_panel_enter_type", "" + r4);
        if (l.v0() == true) goto L10;
        r1 = "2";
    L10:
        i.O(r7.p("mode_key", r1).p("gid", q(r3)));
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public static void o0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "fai_send_pg_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    private static com.yy.yylite.commonbase.hiido.a p(String r1) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r1);
    }

    public static void p0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "line_pg_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static String q(String r1) {
        InterfaceC2522a r0 = e;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.a(r1);
    }

    public static void q0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("function_id", "packet_enter_show").p("room_id", r3));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static int r(String r1) {
        InterfaceC2522a r0 = e;
        if (r0 != null) goto L7;
        return -1;
    L7:
        return r0.b(r1);
    }

    public static void r0(int r3, String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("amount", String.valueOf(r3)).p("room_id", r4).p("function_id", "get_packet_succ_show"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void s(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_all_click").p("gift_id", "" + r3));
    }

    public static void s0(String r3) {
        com.yy.yylite.commonbase.hiido.a r0 = p("20032603");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("mode_key", r1).p("room_id", r3).p("function_id", "get_packet_share_but_click"));
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public static void t(String r4, String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131163").p("uid", com.yy.appbase.account.b.n() + "").p("function_id", "prop_set_num_buttom_click").p("set_buttom_click", r5).p("radio_model", Q(r4)).p("game_id", q(r4)));
    }

    public static void t0() {
        long r0 = d;
        if (r0 > 0) goto L5;
        h.a.f(new ThirdTrackEvent().a(ThirdTrackEvent.y));
        return;
    L5:
        long r2 = System.currentTimeMillis();
        if ((r2 - c) <= r0) goto L10;
        h.a.f(new ThirdTrackEvent().a(ThirdTrackEvent.y));
        c = r2;
        return;
    }

    public static void u(String r3, String r4, String r5, String r6) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129245").p("function_id", "gift_banner_click").p("activity_id", r3).p("banner_source", r4).p("is_video", r5).p("room_type", r6));
    }

    public static void u0(int r2, boolean r3) {
        if (r3 == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("function_id", "bag_panel_send_gift_btn_click");
    L6:
        i.O(r4);
        return;
    L5:
        r4 = com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "gift_btn_click").p("entry_type", String.valueOf(r2));
        goto L6
    }

    public static void v(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_batch_show").p("gift_id", "" + r3));
    }

    public static void v0(String r5, int r6, List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r7, GiftItemInfo r8, int r9, int r10, int r11, int r12, int r13) {
        if (r8 != null) goto L4;
        int r0 = 0;
    L6:
        if (r8 != null) goto L8;
        String r14 = "";
    L10:
        if (r10 != 1) goto L13;
        String r15 = "gift_donate_click";
    L16:
        com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r15).p("room_id", r5).p("tag_name", r14).p("gift_panel_enter_type", "" + r6).p("gift_uid", String.valueOf(r0)).p("group_count", String.valueOf(r9));
        if (l.v0() == false) goto L19;
        String r17 = "1";
    L20:
        com.yy.yylite.commonbase.hiido.a r18 = r16.p("mode_key", r17).p("gid", q(r5));
        if (r11 <= (-1)) goto L25;
        if (r12 <= (-1)) goto L25;
        if (r13 <= (-1)) goto L25;
        r18.p("prop_tab", "" + (r11 + 1));
        r18.p("prop_page", "" + (r12 + 1));
        r18.p("prop_rank", "" + (r13 + 1));
    L25:
        i.O(f(r7, r18));
        return;
    L19:
        r17 = "2";
        goto L20
    L13:
        if (r10 != 2) goto L15;
        r15 = "cont_gift_but_click";
        goto L16
    L15:
        r15 = "";
        goto L16
    L8:
        r14 = r8.getTabId();
        goto L10
    L4:
        r0 = r8.getPropsId();
        goto L6
    }

    public static void w(String r2, String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("gift_uid", r3).p("function_id", "gift_click").p("room_id", r2).p("radio_model", Q(r2)).p("gid", q(r2)));
    }

    private static int w0(int r1) {
        if (r1 != 0) goto L5;
        return r1;
    L5:
        if (r1 != 20994) goto L9;
        return 1;
    L9:
        if (r1 != 20992) goto L13;
        return 2;
    L13:
        if (r1 != 20989) goto L17;
        return 3;
    L17:
        if (r1 != 20988) goto L21;
        return 4;
    L21:
        if (r1 != 20499) goto L25;
        return 5;
    L25:
        if (r1 != 20987) goto L29;
        return 6;
    L29:
        if (r1 != 20984) goto L33;
        return 7;
    L33:
        if (r1 != 20495) goto L37;
        return 8;
    L37:
        if (r1 != 20492) goto L40;
        return 9;
    L40:
        return r1;
    }

    public static void x(String r3, String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_panel_answer_show").p("room_id", r3).p("game_id", r4));
    }

    public static void x0(int r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022478").p("function_id", "gift_guide_click").p("entry_type", String.valueOf(r3)));
    }

    public static void y(String r8, String r9, String r10, int r11, long r12, String r14, boolean r15) {
        String r1 = "1";
        if (r11 != 1) goto L9;
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "weekly_giftpannel_enter_click").p("room_id", r8).p("gift_id", "" + r9).p("owner_id", "" + r12);
        if (r15 == true) goto L8;
        r1 = "2";
    L8:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("activity_status", r1).p("gid", r14);
    L14:
        i.O(r16);
        return;
    L9:
        com.yy.yylite.commonbase.hiido.a r17 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("gift_uid", r9).p("function_id", "gift_describe_click").p("room_id", r8).p("act_url", r10);
        if (r15 == true) goto L13;
        r1 = "2";
    L13:
        r16 = r17.p("activity_status", r1).p("radio_model", Q(r8)).p("gid", q(r8));
        goto L14
    }

    public static void y0(GiftItemInfo r3, String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_send_guide_show");
        if (r3 != null) goto L5;
        String r5 = "";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("gift_uid", r5);
        if (r4 != null) goto L9;
        r4 = "";
    L9:
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("room_id", r4);
        if (l.v0() == false) goto L12;
        String r8 = "1";
    L13:
        i.O(r7.p("mode_key", r8));
        return;
    L12:
        r8 = "2";
        goto L13
    L5:
        r5 = String.valueOf(r3.getPropsId());
        goto L6
    }

    public static void z(String r8, String r9, String r10, int r11, long r12, String r14, boolean r15) {
        String r1 = "1";
        if (r11 != 1) goto L9;
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "weekly_giftpannel_enter_show").p("room_id", r8).p("gift_id", "" + r9);
        if (r15 == true) goto L8;
        r1 = "2";
    L8:
        com.yy.yylite.commonbase.hiido.a r16 = r13.p("activity_status", r1).p("owner_id", "" + r12).p("gid", r14);
    L14:
        i.O(r16);
        return;
    L9:
        com.yy.yylite.commonbase.hiido.a r17 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("gift_uid", r9).p("function_id", "gift_describe_show").p("room_id", r8);
        if (r15 == true) goto L13;
        r1 = "2";
    L13:
        r16 = r17.p("activity_status", r1).p("act_url", r10).p("radio_model", Q(r8)).p("gid", q(r8));
        goto L14
    }

    public static void z0(String r4, int r5, List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r6, GiftItemInfo r7, int r8, int r9, int r10) {
        if (r7 != null) goto L4;
        int r11 = 0;
    L5:
        int r0 = 2;
        if (r10 != 1) goto L8;
        String r12 = "gift_donate_back";
    L11:
        if (r9 != 0) goto L14;
        r0 = 1;
    L14:
        com.yy.yylite.commonbase.hiido.a r13 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r12).p("room_id", r4).p("gift_panel_enter_type", "" + r5).p("gift_uid", String.valueOf(r11)).p("group_count", String.valueOf(r8)).p("if_recipient_success", String.valueOf(r0)).p("gift_error_code", String.valueOf(w0(r9))).p("user_role", String.valueOf(r(r4))).p("gid", q(r4));
        if (l.v0() == false) goto L17;
        String r14 = "1";
    L18:
        i.O(f(r6, r13.p("mode_key", r14)));
        return;
    L17:
        r14 = "2";
        goto L18
    L8:
        if (r10 != 2) goto L10;
        r12 = "cont_gift_back";
        goto L11
    L10:
        r12 = "";
        goto L11
    L4:
        r11 = r7.getPropsId();
        goto L5
    }
}
