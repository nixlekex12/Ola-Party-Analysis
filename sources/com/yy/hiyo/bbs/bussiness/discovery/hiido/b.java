package com.yy.hiyo.bbs.bussiness.discovery.hiido;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.bbs.base.d;
import com.yy.location.e;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.strategy.EDiscoverType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void a(int r0, long r1, long r3, String r5, int r6, int r7, int r8) {
        p(r0, r1, r3, r5, r6, r7, r8);
    }

    private final com.yy.yylite.commonbase.hiido.a b() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20036879");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    private final String c(int r2) {
        return d.a.b(r2);
    }

    public static /* synthetic */ void o(b r12, int r13, long r14, long r16, String r18, int r19, int r20, int r21, int r22, Object r23) {
        if ((r22 & 32) == 0) goto L5;
        int r10 = -1;
    L7:
        if ((r22 & 64) == 0) goto L9;
        int r11 = -1;
    L10:
        r12.n(r13, r14, r16, r18, r19, r10, r11);
        return;
    L9:
        r11 = r21;
        goto L10
    L5:
        r10 = r20;
        goto L7
    }

    private static final void p(int r9, long r10, long r12, String r14, int r15, int r16, int r17) {
        Intrinsics.checkNotNullParameter(r14, "$token");
        e r2 = com.yy.location.d.f(true);
        boolean r3 = false;
        if (r2 != null) goto L5;
    L16:
        boolean r4 = true;
    L18:
        if (((g0) ServiceManagerProxy.getService(g0.class)).m9() == null) goto L20;
        r3 = true;
    L20:
        if (r4 == false) goto L24;
        if (r3 == false) goto L23;
        int r5 = 2;
    L27:
        b r6 = a;
        com.yy.yylite.commonbase.hiido.a r0 = r6.b().p("function_id", "discoverpeople_user_show").p("post_pg_source", r6.c(r9)).p("uid_type", String.valueOf(r10)).p("re_uid", String.valueOf(r12)).p("token", r14).p("source", String.valueOf(r15)).p("location_status", String.valueOf(r5));
        if (r16 < 0) goto L30;
        r0.p("num_id", String.valueOf(r16 + 1));
    L30:
        if (r17 < 0) goto L32;
        r0.p("page_show_source", String.valueOf(r17));
    L32:
        i.O(r0);
        return;
    L23:
        r5 = 1;
        goto L27
    L24:
        if (r3 == false) goto L26;
        r5 = 3;
        goto L27
    L26:
        r5 = 4;
        goto L27
    L5:
        if (r2.f() != 0.0d) goto L7;
        boolean r7 = true;
    L8:
        if (r7 == true) goto L16;
        if (r2.e() != 0.0d) goto L12;
        boolean r8 = true;
    L13:
        if (r8 == true) goto L16;
        r4 = false;
        goto L18
    L12:
        r8 = false;
        goto L13
    L7:
        r7 = false;
        goto L8
    }

    private final String v(long r4) {
        if (r4 != EDiscoverType.DiscoverGroups0.getValue()) goto L6;
        return "2";
    L6:
        if (r4 != EDiscoverType.DiscoverGroups1.getValue()) goto L9;
        return "1";
    L9:
        if (r4 != EDiscoverType.DiscoverGroups2.getValue()) goto L11;
        return "3";
    L11:
        return "0";
    }

    public final void d(int r5, long r6, long r8, @NotNull String r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "token");
        i.O(b().p("function_id", "discoverpeople_arrow_click").p("post_pg_source", c(r5)).p("uid_type", String.valueOf(r6)).p("re_uid", String.valueOf(r8)).p("token", r10).p("source", String.valueOf(r11)));
    }

    public final void e(int r5, long r6, long r8, @NotNull String r10, int r11) {
        Intrinsics.checkNotNullParameter(r10, "token");
        i.O(b().p("function_id", "discoverpeople_avatar_click").p("post_pg_source", c(r5)).p("uid_type", String.valueOf(r6)).p("re_uid", String.valueOf(r8)).p("token", r10).p("source", String.valueOf(r11)));
    }

    public final void f(@NotNull String r5, long r6, long r8, int r10, int r11) {
        Intrinsics.checkNotNullParameter(r5, "token");
        i.O(b().p("function_id", "discoverpeople_else_click").p("token", r5).p("re_uid", String.valueOf(r6)).p("uid_type", String.valueOf(r8)).p("source", String.valueOf(r10)).p("post_pg_source", String.valueOf(r11)));
    }

    public final void g(int r5, long r6, long r8, @NotNull String r10, int r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "token");
        i.O(b().p("function_id", "follow_button_click").p("post_pg_source", c(r5)).p("uid_type", String.valueOf(r6)).p("re_uid", String.valueOf(r8)).p("other_uid", String.valueOf(r8)).p("follow_type", String.valueOf(r12)).p("token", r10).p("source", String.valueOf(r11)));
    }

    public final void h(long r6, @NotNull String r8, int r9) {
        Intrinsics.checkNotNullParameter(r8, "token");
        if (r9 != 2) goto L5;
        String r1 = "40";
    L12:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("follow_uid", String.valueOf(r6)).p("follow_enter_type", r1).p("token", r8).p("source", String.valueOf(r9)));
        return;
    L5:
        if (r9 != 3) goto L7;
        r1 = "41";
        goto L12
    L7:
        if (r9 == 4) goto L9;
        r1 = "";
        goto L12
    L9:
        r1 = "42";
        goto L12
    }

    public final void i(int r4, long r5, long r7, int r9) {
        i.O(b().p("function_id", "discoverpeople_play_click").p("post_pg_source", c(r4)).p("uid_type", String.valueOf(r5)).p("re_uid", String.valueOf(r7)).p("other_uid", String.valueOf(r7)).p("source", String.valueOf(r9)));
    }

    public final void j(int r4, long r5, int r7) {
        i.O(b().p("function_id", "discover_page_stays").p("post_pg_source", c(r4)).p("remain_time", String.valueOf(r5)).p("source", String.valueOf(r7)));
    }

    public final void k(int r5, long r6, long r8, @NotNull String r10, @NotNull String r11, int r12) {
        Intrinsics.checkNotNullParameter(r10, "token");
        Intrinsics.checkNotNullParameter(r11, "jumpTo");
        i.O(b().p("function_id", "discoverpeople_region_click").p("post_pg_source", c(r5)).p("uid_type", String.valueOf(r6)).p("re_uid", String.valueOf(r8)).p("token", r10).p("jump_to", r11).p("source", String.valueOf(r12)));
    }

    public final void l(long r4) {
        i.O(b().p("function_id", "selfie_tag_click").p("uid_type", String.valueOf(r4)).p("tag_detail_pg_source", "13"));
    }

    public final void m(@NotNull String r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "token");
        i.O(b().p("function_id", "discoverpeople_show").p("page_show_source", String.valueOf(r6)).p("token", r5).p("source", String.valueOf(r7)));
    }

    public final void n(final int r12, final long r13, final long r15, @NotNull final String r17, final int r18, final int r19, final int r20) {
        Intrinsics.checkNotNullParameter(r17, "token");
        u.q(new a(r12, r13, r15, r17, r18, r19, r20));
    }

    public final void q(int r5, long r6, @NotNull String r8, int r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r8, "token");
        Intrinsics.checkNotNullParameter(r10, "enterType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_click").p("post_pg_source", c(r5)).p("follow_uid", String.valueOf(r6)).p("follow_enter_type", r10).p("token", r8).p("source", String.valueOf(r9)));
    }

    public final void r(@NotNull String r4, long r5, int r7, int r8, int r9, long r10, int r12) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_region_click").p("room_id", r4).p("channel_online_num", String.valueOf(r5)).p("channel_label", v(r10)).p("channel_order_num", String.valueOf(r7)).p("channel_tab_num", String.valueOf(r8)).p("discoverd_group_source", String.valueOf(r9)).p("channel_recall_type", v(r10)).p("channel_region_type", String.valueOf(r12)));
    }

    public final void s(@NotNull String r4, long r5, int r7, int r8, long r9, int r11) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_click").p("room_id", r4).p("channel_online_num", String.valueOf(r5)).p("channel_label", v(r9)).p("channel_order_num", String.valueOf(r7)).p("discoverd_group_source", String.valueOf(r8)).p("channel_recall_type", v(r9)).p("channel_region_type", String.valueOf(r11)));
    }

    public final void t(@NotNull String r4, long r5, int r7, int r8, long r9, int r11) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_im_group_join_click").p("room_id", r4).p("channel_online_num", String.valueOf(r5)).p("channel_label", v(r9)).p("channel_order_num", String.valueOf(r7)).p("discoverd_group_source", String.valueOf(r8)).p("channel_recall_type", v(r9)).p("channel_region_type", String.valueOf(r11)));
    }

    public final void u(@NotNull String r4, long r5, int r7, int r8, long r9, int r11) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "channel_show").p("room_id", r4).p("channel_online_num", String.valueOf(r5)).p("channel_label", v(r9)).p("channel_order_num", String.valueOf(r7)).p("discoverd_group_source", String.valueOf(r8)).p("channel_recall_type", v(r9)).p("channel_region_type", String.valueOf(r11)));
    }
}
