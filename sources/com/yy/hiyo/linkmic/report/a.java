package com.yy.hiyo.linkmic.report;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a s() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60022495");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    private final void t(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    public void A(int r3, boolean r4, long r5) {
        com.yy.yylite.commonbase.hiido.a r6 = s().p("wait_list_number", String.valueOf(r3));
        if (r4 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r6.p("live_type", r7).p("line_price", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(\"wait_list_n…t(\"line_price\", \"$price\")");
        t(r8, "wait_list_show");
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public void a(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = s().p("is_allow_connect_mic", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"is_allow_connect_mic\", \"$isAllow\")");
        t(r4, "allow_connect_mic_bnt_click");
    }

    public void b(boolean r4, long r5) {
        com.yy.yylite.commonbase.hiido.a r0 = s().p("cid", com.yy.appbase.extensions.a.a());
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("live_type", r6).p("line_price", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(\"cid\", getVo…t(\"line_price\", \"$price\")");
        t(r7, "apply_list_audio_join_click");
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public void c() {
        t(s(), "apply_list_quit_click");
    }

    public void d(boolean r4, long r5) {
        com.yy.yylite.commonbase.hiido.a r0 = s().p("cid", com.yy.appbase.extensions.a.a());
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r0.p("live_type", r6).p("line_price", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(\"cid\", getVo…t(\"line_price\", \"$price\")");
        t(r7, "apply_list_video_join_click");
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public void e(long r1) {
        t(s(), "big_window_hang_up_click");
    }

    public void f(long r1) {
        t(s(), "big_window_picture_click");
    }

    public void g(long r1) {
        t(s(), "big_window_switch_click");
    }

    public void h(long r1) {
        t(s(), "big_window_turn_camera_click");
    }

    public void i(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "invite_popup_audio_join_click");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void j(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "invite_popup_reject_click");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void k(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "invite_popup_video_join_click");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void l(long r2, boolean r4, long r5) {
        com.yy.yylite.commonbase.hiido.a r3 = s().p("opposite_uid", String.valueOf(r2));
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r3.p("live_type", r6).p("line_price", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(\"opposite_ui…t(\"line_price\", \"$price\")");
        t(r7, "online_list_invite_click");
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public void m(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "connect_setting_price_level");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void n(long r1) {
        t(s(), "small_window_hang_up_click");
    }

    public void o(long r1) {
        t(s(), "small_window_picture_click");
    }

    public void p(long r1) {
        t(s(), "small_window_switch_click");
    }

    public void q(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = s().p("opposite_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"opposite_uid\", \"$oppositeUid\")");
        t(r3, "wait_list_accept_click");
    }

    public void r(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = s().p("opposite_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event().put(\"opposite_uid\", \"$oppositeUid\")");
        t(r3, "wait_list_delete_click");
    }

    public void u(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = s().p("is_allow_connect_mic", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"is_allow_connect_mic\", \"$isAllow\")");
        t(r4, "allow_connect_mic_bnt_show");
    }

    public void v(long r1) {
        t(s(), "big_window_show");
    }

    public void w(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "invite_popup_show");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void x(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "online_list_show");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void y(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = s();
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("live_type", r5).p("line_price", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"live_type\",…t(\"line_price\", \"$price\")");
        t(r6, "connect_setting");
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public void z(long r1) {
        t(s(), "small_window_show");
    }
}
