package com.duowan.hiyo.dress.innner.business.hiido;

import com.duowan.hiyo.dress.innner.service.CollectTab;
import com.duowan.hiyo.dress.innner.service.TopMallTab;
import com.duowan.hiyo.dress.innner.service.WardrobeTab;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    @NotNull
    private static final String d = null;

    static {
        a = new e();
        b = "0";
        c = "1";
        d = "2";
    }

    private e() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void l0(e r0, String r1, String r2, Map r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.j0(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m0(e r0, String r1, Map r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.k0(r1, r2);
    }

    private final String o() {
        return ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).sN().b();
    }

    public final void A() {
        k0("goods_history_click", j0.e(o.a("gid", o())));
    }

    public final void B(@NotNull com.duowan.hiyo.dress.innner.service.c r13, @NotNull String r14, int r15, long r16, int r18, long r19, int r21, boolean r22, @NotNull String r23, @NotNull String r24, @NotNull String r25, @Nullable TopMallTab r26) {
        Intrinsics.checkNotNullParameter(r13, "id");
        Intrinsics.checkNotNullParameter(r14, "result");
        Intrinsics.checkNotNullParameter(r23, "productValidityTime");
        Intrinsics.checkNotNullParameter(r24, "price");
        Intrinsics.checkNotNullParameter(r25, "gid");
        String r7 = "1";
        if (r22 == false) goto L5;
        String r8 = "1";
    L7:
        if ((r26 instanceof WardrobeTab) == false) goto L10;
    L13:
        j0("60131192", "goods_selected_click", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r13.b())), o.a("scene_id", String.valueOf(r15)), o.a("fitting_result_status", r14), o.a("tab_id", String.valueOf(r16)), o.a("tab_location", String.valueOf(r18)), o.a("sub_tab_id", String.valueOf(r19)), o.a("sub_tab_location", String.valueOf(r21)), o.a("mode", r8), o.a("type", String.valueOf(r13.a())), o.a("product_validity_time", r23), o.a("product_price", r24), o.a("gid", r25), o.a("tab_type", r7)}));
        return;
    L10:
        if ((r26 instanceof CollectTab) == false) goto L12;
        r7 = "2";
        goto L13
    L12:
        r7 = "3";
        goto L13
    L5:
        r8 = "0";
        goto L7
    }

    public final void C(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k0("goods_shelf_gift_click", j0.e(o.a("gid", r2)));
    }

    public final void D(boolean r6, @NotNull com.duowan.hiyo.dress.innner.service.c r7, int r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "id");
        Intrinsics.checkNotNullParameter(r9, "gid");
        if (r6 == false) goto L5;
        String r10 = "1";
    L6:
        k0("goods_shelf_one_level_tab_click", j0.k(new Pair[]{o.a("tab_id", String.valueOf(r7.b())), o.a("type", String.valueOf(r7.a())), o.a("tab_location", String.valueOf(r8)), o.a("mode", r10), o.a("gid", r9)}));
        return;
    L5:
        r10 = "0";
        goto L6
    }

    public final void E(boolean r6, @NotNull com.duowan.hiyo.dress.innner.service.c r7, int r8, @NotNull String r9, @Nullable TopMallTab r10) {
        Intrinsics.checkNotNullParameter(r7, "id");
        Intrinsics.checkNotNullParameter(r9, "gid");
        String r1 = "1";
        if (r6 == false) goto L5;
        String r11 = "1";
    L7:
        if ((r10 instanceof WardrobeTab) == false) goto L10;
    L13:
        k0("goods_shelf_two_level_tab_click", j0.k(new Pair[]{o.a("tab_id", String.valueOf(r7.b())), o.a("type", String.valueOf(r7.a())), o.a("tab_location", String.valueOf(r8)), o.a("mode", r11), o.a("gid", r9), o.a("tab_type", r1)}));
        return;
    L10:
        if ((r10 instanceof CollectTab) == false) goto L12;
        r1 = "2";
        goto L13
    L12:
        r1 = "3";
        goto L13
    L5:
        r11 = "0";
        goto L7
    }

    public final void F(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "collectOperation");
        j0("60131092", "goods_long_press_click", j0.k(new Pair[]{o.a("gid", o()), o.a("favorite_status", r4)}));
    }

    public final void G(int r3) {
        j0("60131092", "makeup_tab_click", j0.e(o.a("mode", String.valueOf(r3))));
    }

    public final void H() {
        k0("mall_show", j0.e(o.a("gid", o())));
    }

    public final void I() {
        m0(this, "more_click", null, 2, null);
    }

    public final void J() {
        m0(this, "more_coupon_redpoint_click", null, 2, null);
    }

    public final void K() {
        m0(this, "more_coupon_redpoint_show", null, 2, null);
    }

    public final void L() {
        m0(this, "more_coupon_renew_clikc", null, 2, null);
    }

    public final void M() {
        m0(this, "more_detail_show", null, 2, null);
    }

    public final void N() {
        m0(this, "more_gender_click", null, 2, null);
    }

    public final void O() {
        m0(this, "more_history_click", null, 2, null);
    }

    public final void P() {
        m0(this, "more_redpoint_show", null, 2, null);
    }

    public final void Q() {
        m0(this, "more_set_click", null, 2, null);
    }

    public final void R() {
        m0(this, "more_set_redpoint_show", null, 2, null);
    }

    public final void S(int r3) {
        j0("60131183", "mount_buy_buttonA_click", j0.e(o.a("goods_rank", String.valueOf(r3 + 1))));
    }

    public final void T(int r3) {
        j0("60131183", "mount_buy_buttonB_click", j0.e(o.a("goods_rank", String.valueOf(r3 + 1))));
    }

    public final void U(@NotNull com.duowan.hiyo.dress.innner.service.c r4, long r5, long r7) {
        Intrinsics.checkNotNullParameter(r4, "id");
        j0("60131092", "mount_detail_time_click", j0.k(new Pair[]{o.a("type", String.valueOf(r4.a())), o.a("goods_id", String.valueOf(r4.b())), o.a("product_validity_time", String.valueOf(r5)), o.a("product_price", String.valueOf(r7))}));
    }

    public final void V(int r3) {
        j0("60131183", "show_effect_preview_tab_click", j0.e(o.a("effect_rank", String.valueOf(r3 + 1))));
    }

    public final void W(int r3) {
        j0("60131092", "mount_tab_click", j0.e(o.a("mode", String.valueOf(r3))));
    }

    public final void X(boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        k0("personal_profile_gift_click", j0.k(new Pair[]{o.a("reciever_identity", r7), o.a("gid", r6)}));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public final void Y(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "collectOperation");
        j0("60131092", "favorite_key_click", j0.k(new Pair[]{o.a("gid", o()), o.a("favorite_status", r4)}));
    }

    public final void Z(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k0("receive_goods_pop_window_check_click", j0.e(o.a("gid", r2)));
    }

    public final void a(boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        k0("buy_surplus goods_click", j0.k(new Pair[]{o.a("mode", r7), o.a("gid", r6)}));
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void a0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k0("receive_goods_pop_window_pg_show", j0.e(o.a("gid", r2)));
    }

    public final void b(boolean r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "failReason");
        Intrinsics.checkNotNullParameter(r7, "gid");
        if (r5 == false) goto L5;
        String r8 = "1";
    L6:
        k0("available_buy_popup_show", j0.k(new Pair[]{o.a("mode", r8), o.a("fail_reason", r6), o.a("gid", r7)}));
        return;
    L5:
        r8 = "0";
        goto L6
    }

    public final void b0() {
        k0("recharge_entry_click", j0.e(o.a("gid", o())));
    }

    public final void c() {
        k0("cancel_all_selections_click", j0.e(o.a("gid", o())));
    }

    public final void c0(int r3) {
        j0("60131192", "recommend_goods_pop_window_close_click", j0.k(new Pair[]{o.a("recommend_pop_window_rank", String.valueOf(r3)), o.a("gid", o())}));
    }

    public final void d() {
        k0("cancel_click", j0.e(o.a("gid", o())));
    }

    public final void d0(int r3) {
        j0("60131192", "recommend_goods_pop_window_no_reminder_click", j0.k(new Pair[]{o.a("recommend_pop_window_rank", String.valueOf(r3)), o.a("gid", o())}));
    }

    public final void e(boolean r5) {
        if (r5 == false) goto L4;
        String r6 = "1";
    L5:
        j0("60131092", "wish_list_buy_send_click", j0.k(new Pair[]{o.a("gid", o()), o.a("mode", r6)}));
        return;
    L4:
        r6 = "0";
        goto L5
    }

    public final void e0(int r3) {
        j0("60131192", "recommend_goods_pop_window_pg_show", j0.k(new Pair[]{o.a("recommend_pop_window_rank", String.valueOf(r3)), o.a("gid", o())}));
    }

    public final void f(@NotNull com.duowan.hiyo.dress.innner.service.c r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "id");
        if (r6 == false) goto L5;
        String r7 = "wish_list_rec_goods_selected_click";
    L6:
        j0("60131092", r7, j0.k(new Pair[]{o.a("gid", o()), o.a("goods_id", String.valueOf(r5.b())), o.a("type", String.valueOf(r5.a()))}));
        return;
    L5:
        r7 = "wish_list_pg_goods_selected_click";
        goto L6
    }

    public final void f0(int r3) {
        j0("60131192", "recommend_goods_pop_window_try_on_click", j0.k(new Pair[]{o.a("recommend_pop_window_rank", String.valueOf(r3)), o.a("gid", o())}));
    }

    public final void g() {
        j0("60131092", "wish_list_send_click", j0.e(o.a("gid", o())));
    }

    public final void g0() {
        k0("recovery_click", j0.e(o.a("gid", o())));
    }

    public final void h(int r3) {
        j0("60131092", "clothes_tab_click", j0.e(o.a("mode", String.valueOf(r3))));
    }

    public final void h0(long r2, long r4, int r6) {
        k0("renew_tip_off_click", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4)), o.a("pg_source", String.valueOf(r6))}));
    }

    public final void i(int r4, @NotNull String r5, int r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        Intrinsics.checkNotNullParameter(r7, "actId");
        if (r8 == false) goto L5;
        String r9 = "1";
    L6:
        k0("dress_up_mall_gift_shelf_panel_pg_show", j0.k(new Pair[]{o.a("plugin_mode", String.valueOf(r4)), o.a("plugin_id", r5), o.a("into_mall_source", String.valueOf(r6)), o.a("activity_id", r7), o.a("mode", r9), o.a("gid", r5)}));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void i0(long r2, long r4, int r6) {
        k0("renew_tip_on_click", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r2)), o.a("renew_id", String.valueOf(r4)), o.a("pg_source", String.valueOf(r6))}));
    }

    public final void j() {
        k0("fitting_buy_click", j0.e(o.a("gid", o())));
    }

    public final void j0(@NotNull String r2, @NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r2, "eventId");
        Intrinsics.checkNotNullParameter(r3, "functionId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d(r2).e(r3).q(r4));
    }

    public final void k() {
        l0(this, "60131183", "free_exp_tactic_pop_window_button_click", null, 4, null);
    }

    public final void k0(@NotNull String r3, @Nullable Map<String, String> r4) {
        Intrinsics.checkNotNullParameter(r3, "functionId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131092").e(r3).q(r4));
    }

    public final void l() {
        l0(this, "60131183", "free_exp_tactic_pop_window_pg_show", null, 4, null);
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k0("friends_list_gift_click", j0.e(o.a("gid", r2)));
    }

    public final void n() {
        k0("gender_exchange_click", j0.e(o.a("gid", o())));
    }

    public final void n0(@Nullable TopMallTab r6) {
        boolean r0 = r6 instanceof WardrobeTab;
        if (r0 == false) goto L6;
        String r1 = "1";
    L9:
        if (r0 == false) goto L11;
        String r2 = "wardrobe_panel_show";
    L12:
        Pair[] r3 = new Pair[3];
        if (r6 == null) goto L18;
        com.duowan.hiyo.dress.innner.service.c r7 = r6.getKey();
        if (r7 == null) goto L18;
        String r8 = Integer.valueOf(r7.a()).toString();
        if (r8 == null) goto L18;
    L19:
        r3[0] = o.a("type", r8);
        r3[1] = o.a("gid", o());
        r3[2] = o.a("tab_type", r1);
        j0("60131092", r2, j0.k(r3));
        return;
    L18:
        r8 = "";
        goto L19
    L11:
        r2 = "shelf_panel_show";
        goto L12
    L6:
        if ((r6 instanceof CollectTab) == false) goto L8;
        r1 = "2";
        goto L9
    L8:
        r1 = "3";
        goto L9
    }

    public final void o0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k0("reset_click", j0.e(o.a("gid", r2)));
    }

    @NotNull
    public final String p() {
        return b;
    }

    public final void p0() {
        k0("returns_recently_saved_shape_click", j0.e(o.a("gid", o())));
    }

    @NotNull
    public final String q() {
        return c;
    }

    public final void q0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k0("save_click", j0.e(o.a("gid", r2)));
    }

    @NotNull
    public final String r() {
        return d;
    }

    public final void r0(boolean r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "gid");
        Intrinsics.checkNotNullParameter(r8, "route");
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        k0("shopping_buy_click", j0.k(new Pair[]{o.a("mode", r9), o.a("gid", r7), o.a("route", r8)}));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void s(boolean r9, @NotNull com.duowan.hiyo.dress.innner.service.c r10, boolean r11, @NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r10, "id");
        Intrinsics.checkNotNullParameter(r12, "gid");
        Intrinsics.checkNotNullParameter(r13, "route");
        String r2 = "1";
        if (r9 == false) goto L5;
        Object r14 = "1";
    L6:
        Pair[] r4 = new Pair[6];
        r4[0] = o.a("goods_id", String.valueOf(r10.b()));
        r4[1] = o.a("type", String.valueOf(r10.a()));
        r4[2] = o.a("mode", r14);
        r4[3] = o.a("gid", r12);
        r4[4] = o.a("route", r13);
        if (r11 == true) goto L10;
        r2 = "0";
    L10:
        r4[5] = o.a("click_status", r2);
        k0("gift_shopping_panel_selected_goods_click", j0.k(r4));
        return;
    L5:
        r14 = "0";
        goto L6
    }

    public final void s0(boolean r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r7, "gid");
        Intrinsics.checkNotNullParameter(r8, "route");
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        k0("shopping_recharge_entry_click", j0.k(new Pair[]{o.a("mode", r9), o.a("gid", r7), o.a("route", r8)}));
        return;
    L5:
        r9 = "0";
        goto L6
    }

    public final void t(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "activityId");
        Intrinsics.checkNotNullParameter(r5, "gid");
        k0("goods_detail_pg_act_banner_click", j0.k(new Pair[]{o.a("activity_id", r4), o.a("gid", r5)}));
    }

    public final void t0(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "route");
        j0("60131092", "shopping_show", j0.k(new Pair[]{o.a("gid", o()), o.a("route", r5)}));
    }

    public final void u(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "activityId");
        Intrinsics.checkNotNullParameter(r5, "gid");
        k0("goods_detail_pg_act_banner_pg_show", j0.k(new Pair[]{o.a("activity_id", r4), o.a("gid", r5)}));
    }

    public final void u0(boolean r4) {
        Pair[] r0 = new Pair[2];
        r0[0] = o.a("gid", o());
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        r0[1] = o.a("uid_type", r5);
        j0("60131092", "wish_list_show", j0.k(r0));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void v(@NotNull com.duowan.hiyo.dress.innner.service.c r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "id");
        Intrinsics.checkNotNullParameter(r6, "gid");
        k0("goods_detail_pg_gift_click", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r5.b())), o.a("type", String.valueOf(r5.a())), o.a("gid", r6)}));
    }

    public final void v0() {
        j0("60131092", "wish_list_panel_show", j0.e(o.a("gid", o())));
    }

    public final void w(int r3) {
        j0("60131183", "goods_detail_pg_show", j0.e(o.a("goods_rank", String.valueOf(r3 + 1))));
    }

    public final void w0() {
        l0(this, "60131183", "switch_second_confirm_pop_window_button_click", null, 4, null);
    }

    public final void x(@NotNull com.duowan.hiyo.dress.innner.service.c r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        k0("goods_details_buy_click", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r4.b())), o.a("type", String.valueOf(r4.a())), o.a("gid", o())}));
    }

    public final void x0() {
        l0(this, "60131183", "switch_second_confirm_pop_window_pg_show", null, 4, null);
    }

    public final void y(@NotNull com.duowan.hiyo.dress.innner.service.c r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        k0("goods_details_entry_click", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r4.b())), o.a("type", String.valueOf(r4.a())), o.a("gid", o())}));
    }

    public final void y0(boolean r4, @NotNull com.duowan.hiyo.dress.innner.service.c r5) {
        Intrinsics.checkNotNullParameter(r5, "id");
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        k0("wardrobe_tab_click", j0.k(new Pair[]{o.a("type", String.valueOf(r5.a())), o.a("mode", r6), o.a("gid", o())}));
        return;
    L5:
        r6 = "0";
        goto L6
    }

    public final void z(@NotNull com.duowan.hiyo.dress.innner.service.c r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        k0("goods_details_show", j0.k(new Pair[]{o.a("goods_id", String.valueOf(r4.b())), o.a("type", String.valueOf(r4.a())), o.a("gid", o())}));
    }

    public final void z0() {
        k0("withdraw_click", j0.e(o.a("gid", o())));
    }
}
