package com.yy.hiyo.channel.cbase.channelhiido;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final com.yy.yylite.commonbase.hiido.a l() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045047");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a z() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045525");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(MULTIVIDEO_EVENT_ID)");
        return r0;
    }

    public final void A(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "multiple_video_administrators_click").p("room_id", r4));
    }

    public final void B(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "multiple_video_manager_selected_successful_settings").p("room_id", r4).p("uid", String.valueOf(r5)));
    }

    public final void C(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "one_close_mic_click").p("room_id", r4));
    }

    public final void D() {
        i.O(z().p("function_id", "online_list_invite_click"));
    }

    public final void E() {
        i.O(l().p("function_id", "mic_bit_open_video_click"));
    }

    public final void F() {
        i.O(l().p("function_id", "popover_accept_click"));
    }

    public final void G(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "self_camera_flip");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("camerapos", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void H(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "self_microphone_switching");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("isopen", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void I() {
        i.O(l().p("function_id", "self_out_live"));
    }

    public final void J(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "self_camera_switching");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("isopen", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void K(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "left_stroke_right_slide_click");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void L(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "song_list_click").p("room_id", r4));
    }

    public final void M(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "special_effects_video_party_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("ischoice", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void N(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "guest_toolbox_button_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("clickers_role", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void O(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "turn_off_user_microphone_click").p("room_id", r4).p("uid", String.valueOf(r5)));
    }

    public final void P(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "guest_camera_switch_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("isopen", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void a() {
        i.O(z().p("function_id", "accept_invitation_no"));
    }

    public final void b() {
        i.O(z().p("function_id", "accept_invitation_popover_show"));
    }

    public final void c() {
        i.O(z().p("function_id", "accept_invitation_yes"));
    }

    public final void d() {
        i.O(l().p("function_id", "add_button_click"));
    }

    public final void e() {
        i.O(l().p("function_id", "owner_background_music_click"));
    }

    public final void f() {
        i.O(l().p("function_id", "change_room_button_click"));
    }

    public final void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "close_ktv_plugin_click").p("room_id", r4));
    }

    public final void h(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "close_mic_button_click").p("room_id", r4));
    }

    public final void i(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "close_one_key_closed_mode_click").p("room_id", r4));
    }

    public final void j(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "cut_song_click").p("room_id", r4));
    }

    public final void k(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "down_switch_room_click").p("room_id", r4));
    }

    public final void m(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "guest_flip_camera_click");
        if (r4 == false) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("camerapos", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void n(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "guest_input_box_button_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("clickers_role", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void o(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "ktv_plug_in_entry_click").p("room_id", r4));
    }

    public final void p(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "ktv_plug_in_pause_click").p("room_id", r4));
    }

    public final void q(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "ktv_plug_in_play_click").p("room_id", r4));
    }

    public final void r(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "specialId");
        i.O(z().p("function_id", "light_effects_confirm_click").p("special_id", r4));
    }

    public final void s() {
        i.O(z().p("function_id", "light_effects_open_click"));
    }

    public final void t() {
        i.O(l().p("function_id", "owner_manage_guest_close_live"));
    }

    public final void u() {
        i.O(l().p("function_id", "owner_manage_guest_out_live"));
    }

    public final void v(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "owner_manage_guest_camera_switch");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("isopen", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void w() {
        i.O(l().p("function_id", "guest_mask_click"));
    }

    public final void x(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = l().p("function_id", "guest_microphone_switching_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("isopen", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void y(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(z().p("function_id", "minimize_click").p("room_id", r4));
    }
}
