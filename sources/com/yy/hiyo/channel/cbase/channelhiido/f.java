package com.yy.hiyo.channel.cbase.channelhiido;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    @NotNull
    private static String b;

    @NotNull
    private static String c;

    @NotNull
    private static String d;

    @NotNull
    private static String e;

    static {
        a = new f();
        b = "";
        c = "";
        d = "1";
        e = "1";
    }

    private f() {
    }

    private static final void F0(String r3) {
        Intrinsics.checkNotNullParameter(r3, "$roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035845").p("function_id", "slither_sound_panel").p("room_id", r3).p("radio_model", d));
    }

    private final void K0(String r3, String r4, String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o();
        if (r0 == null) goto L17;
        r0.d("20035845");
        r0.p("function_id", r3);
        r0.p("room_id", r4 + '#' + r5);
        r0.p("app", "olaparty");
        r0.p("gid", b);
        j r6 = ((l) ServiceManagerProxy.getService(l.class)).tm(r4);
        String r7 = null;
        if (r6 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r6.R2();
        if (r8 == null) goto L9;
        ChannelPluginData r9 = r8.yf();
    L10:
        if (r9 == null) goto L12;
        r7 = r9.getRoomType();
    L12:
        if (r7 != null) goto L14;
        r7 = "1";
    L15:
        r0.p("room_type", r7);
        i.O(r0);
        return;
    L14:
        Intrinsics.checkNotNullExpressionValue(r7, "pluginData?.roomType ?: \"1\"");
    L9:
        r9 = null;
        goto L10
    }

    public static /* synthetic */ void a(String r0) {
        F0(r0);
    }

    private final com.yy.yylite.commonbase.hiido.a b() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035845").p("room_id", c).p("gid", b);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"200358…         .put(\"gid\", gid)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a c() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", c).p("gid", b).p("mode_key", "2");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"200288…    .put(\"mode_key\", \"2\")");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a d() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20028823\")");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a e() {
        com.yy.yylite.commonbase.hiido.a r0 = b().p("radio_model", d);
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(\"radio_model\", mVideoMode)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a f() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("radio_model", d);
        Intrinsics.checkNotNullExpressionValue(r0, "event2().put(\"radio_model\", mVideoMode)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a g() {
        com.yy.yylite.commonbase.hiido.a r0 = i().p("radio_model", d);
        Intrinsics.checkNotNullExpressionValue(r0, "eventUserRole().put(\"radio_model\", mVideoMode)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a h() {
        com.yy.yylite.commonbase.hiido.a r0 = j().p("radio_model", d);
        Intrinsics.checkNotNullExpressionValue(r0, "eventUserRole2().put(\"radio_model\", mVideoMode)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a i() {
        com.yy.yylite.commonbase.hiido.a r0 = b().p("mUserRole", e);
        Intrinsics.checkNotNullExpressionValue(r0, "event().put(\"mUserRole\", mUserRole)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a j() {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("mUserRole", e);
        Intrinsics.checkNotNullExpressionValue(r0, "event2().put(\"mUserRole\", mUserRole)");
        return r0;
    }

    public final void A(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60022495");
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("live_type", r5).p("line_price", String.valueOf(r4)).p("function_id", "connect_mic_btn_click"));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void A0() {
        i.O(f().p("function_id", "find_pg_singer_click"));
    }

    public final void B(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035845").p("function_id", "close_sound_panel_click").p("room_id", r4).p("radio_model", d));
    }

    public final void B0() {
        i.O(h().p("function_id", "music_list_click"));
    }

    public final void C(int r4) {
        i.O(e().p("function_id", "delete_character_sticker").p("character_sticker_id", String.valueOf(r4)));
    }

    public final void C0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(f().p("function_id", "musci_list_del_but_click").p("musci_del_type", r4));
    }

    public final void D(int r4) {
        i.O(e().p("function_id", "drag_character_sticker").p("character_sticker_id", String.valueOf(r4)));
    }

    public final void D0() {
        i.O(h().p("function_id", "music_panel_click"));
    }

    public final void E(int r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = b().p("function_id", "filter_panel_click").p("filter_id", String.valueOf(r4));
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        i.O(r6.p("if_download", r7));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public final void E0(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "roomId");
        u.q(new e(r2));
    }

    public final void F(int r4) {
        if (r4 > 0) goto L5;
        com.yy.yylite.commonbase.hiido.a r5 = b().p("function_id", "filter_panel_show");
    L6:
        i.O(r5);
        return;
    L5:
        r5 = b().p("function_id", "filter_panel_show").p("filter_id", String.valueOf(r4));
        goto L6
    }

    public final void G() {
        i.O(d().p("function_id", "follow_button_guide_animation_show"));
    }

    public final void G0(int r4) {
        i.O(e().p("function_id", "character_sticker_panel_click").p("character_sticker_id", String.valueOf(r4)));
    }

    public final void H() {
        i.O(d().p("function_id", "fair_send_gift_follow_guide_click"));
    }

    public final void H0(int r4) {
        i.O(e().p("function_id", "edit_character_sticker_click").p("character_sticker_id", String.valueOf(r4)));
    }

    public final void I() {
        i.O(d().p("function_id", "fair_send_gift_follow_guide_show"));
    }

    public final void I0() {
        i.O(e().p("function_id", "character_sticker_panel_show"));
    }

    public final void J() {
        i.O(b().p("function_id", "accept_gifts_list_panel_show"));
    }

    public final void J0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "ids");
        i.O(e().p("function_id", "character_stream_show").p("character_sticker_id", r4));
    }

    public final void K() {
        i.O(f().p("function_id", "ktv_his_find_click"));
    }

    public final void L() {
        i.O(c().p("function_id", "guide_click"));
    }

    public final void L0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "density");
        i.O(b().p("function_id", "cosmetic_ trim_plastic").p("numerical_value", r4));
    }

    public final void M() {
        i.O(c().p("function_id", "guide_show"));
    }

    public final void M0(int r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = b().p("function_id", "tool_panel_click").p("tool_type", String.valueOf(r4));
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        i.O(r6.p("radio_model", r7));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public final void N(long r4) {
        i.O(d().p("function_id", "live_ended_follow_btn_click").p("other_uid", String.valueOf(r4)));
    }

    public final void N0(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60022495").p("function_id", "connect_mic_btn_status_show").p("wait_list_number", String.valueOf(r4)));
    }

    public final void O() {
        i.O(d().p("function_id", "live_ended_follow_btn_show"));
    }

    public final void O0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(f().p("function_id", "upload_enter_click").p("upload_enter_type", r4));
    }

    public final void P() {
        i.O(d().p("function_id", "live_ended_pg_show"));
    }

    public final void P0(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = b().p("function_id", "open_vedio_but_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("switch_type", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void Q(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(d().p("function_id", "live_ended_video_list_click").p("target_room_id", r4).p("enter_room_type", "75"));
    }

    public final void Q0(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = b().p("function_id", "open_vedio_but_show");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("switch_type", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void R() {
        i.O(d().p("function_id", "live_ended_video_list_show"));
    }

    public final void R0(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "codeRate");
        Intrinsics.checkNotNullParameter(r5, "usedQuality");
        Intrinsics.checkNotNullParameter(r6, "availableHighestQuality");
        StatisContent r0 = new StatisContent();
        r0.h("act", "hagoperf");
        r0.h("perftype", "watchquality");
        r0.h("sfield", r4);
        r0.h("sfieldtwo", r5);
        r0.h("sfieldthree", r6);
        i.M(r0);
    }

    public final void S(int r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = b().p("function_id", "mask_panel_click").p("mask_id", String.valueOf(r4));
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        i.O(r6.p("if_download", r7));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    public final void S0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        d = r2;
    }

    public final void T(int r4) {
        if (r4 > 0) goto L5;
        com.yy.yylite.commonbase.hiido.a r5 = b().p("function_id", "mask_panel_show");
    L6:
        i.O(r5);
        return;
    L5:
        r5 = b().p("function_id", "mask_panel_show").p("mask_id", String.valueOf(r4));
        goto L6
    }

    public final void U(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "musicId");
        Intrinsics.checkNotNullParameter(r4, "mode");
        i.O(f().p("function_id", "ktv_start_but_click").p("musci_id", r3));
    }

    public final void V() {
        i.O(d().p("function_id", "online_audience_entry_click"));
    }

    public final void W(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(f().p("function_id", "musci_list_click").p("musci_list_enter_type", r4));
    }

    public final void X(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035845").p("function_id", "open_sound_panel_click").p("room_id", r4).p("radio_model", d));
    }

    public final void Y() {
        i.O(f().p("function_id", "ktv_pause_but_click"));
    }

    public final void Z(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035845").p("function_id", "start_sound_click").p("room_id", r4).p("sound_id", String.valueOf(r5)).p("radio_model", d));
    }

    public final void a0(int r4) {
        i.O(c().p("function_id", "quality_swith_click").p("quality", String.valueOf(r4)));
    }

    public final void b0() {
        i.O(c().p("function_id", "quality_swith_show"));
    }

    public final void c0() {
        i.O(h().p("function_id", "ktv_voice_but_click"));
    }

    public final void d0() {
        i.O(f().p("function_id", "find_pg_ranks_click"));
    }

    public final void e0(boolean r5, boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "targetRoomId");
        com.yy.yylite.commonbase.hiido.a r0 = b().p("function_id", "cancel_record_click");
        String r1 = "1";
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r0.p("music_status", r8);
        if (r5 == false) goto L9;
        r1 = "2";
    L9:
        i.O(r9.p("live_mode", r1).p("room_id", r7));
        return;
    L5:
        r8 = "2";
        goto L6
    }

    public final void f0(int r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "targetRoomId");
        Intrinsics.checkNotNullParameter(r7, "endType");
        i.O(b().p("function_id", "end_shoot").p("time_duration", String.valueOf(r5)).p("end_type", r7).p("file_size", String.valueOf(r4)).p("room_id", r6));
    }

    public final void g0(boolean r5, boolean r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r7, "targetRoomId");
        com.yy.yylite.commonbase.hiido.a r0 = b().p("function_id", "start_shoot");
        String r1 = "1";
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r0.p("music_status", r8);
        if (r5 == false) goto L9;
        r1 = "2";
    L9:
        i.O(r9.p("live_mode", r1).p("room_id", r7));
        return;
    L5:
        r8 = "2";
        goto L6
    }

    public final void h0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "cancel_butten_click").p("room_id", r4));
    }

    public final void i0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "share_button_click").p("room_id", r4));
    }

    public final void j0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "save_button_click").p("room_id", r4));
    }

    @NotNull
    public final String k() {
        return d;
    }

    public final void k0(@NotNull String r5, boolean r6, @NotNull String r7, long r8, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r5, "targetRoomId");
        Intrinsics.checkNotNullParameter(r7, "postId");
        Intrinsics.checkNotNullParameter(r10, CrashHianalyticsData.MESSAGE);
        com.yy.yylite.commonbase.hiido.a r9 = b().p("function_id", "share_success").p("post_id", r7);
        if (r6 == false) goto L5;
        String r11 = "1";
    L6:
        i.O(r9.p("publish_result", r11).p("time_duration", String.valueOf(r8)).p(CrashHianalyticsData.MESSAGE, r10).p("room_id", r5));
        return;
    L5:
        r11 = "2";
        goto L6
    }

    public final void l(@NotNull j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        String r0 = r3.e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        c = r0;
        String r1 = r3.R2().yf().getId();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.pluginService.curPluginData.id");
        b = r1;
        e = String.valueOf(r3.t3().d4());
    }

    public final void l0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "edit_click").p("room_id", r4));
    }

    public final void m(int r4) {
        i.O(c().p("function_id", "live_quality").p("quality", String.valueOf(r4)));
    }

    public final void m0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "edit_next_click").p("room_id", r4));
    }

    public final void n() {
        i.O(d().p("function_id", "audience_click"));
    }

    public final void n0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "edit_page_show").p("room_id", r4));
    }

    public final void o(int r4) {
        i.O(c().p("function_id", "view_quality").p("quality", String.valueOf(r4)));
    }

    public final void o0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "targetRoomId");
        i.O(b().p("function_id", "edit_page_show").p("room_id", r4));
    }

    public final void p() {
        i.O(d().p("function_id", "audience_show"));
    }

    public final void p0() {
        i.O(b().p("function_id", "authorization_pop_show"));
    }

    public final void q() {
        i.O(d().p("function_id", "audience_slide"));
    }

    public final void q0() {
        i.O(f().p("function_id", "musci_pg_find_but_click"));
    }

    public final void r() {
        i.O(c().p("function_id", "badnet_show"));
    }

    public final void r0(boolean r3, long r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60022495");
        if (r3 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("live_type", r5).p("line_price", String.valueOf(r4)).p("function_id", "connect_mic_btn_show"));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void s() {
        i.O(b().p("function_id", "cosmetic_panel_show"));
    }

    public final void s0() {
        i.O(g().p("function_id", "music_continue_click"));
    }

    public final void t(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "density");
        i.O(b().p("function_id", "cosmetic_ trim_buffing").p("numerical_value", r4));
    }

    public final void t0() {
        i.O(g().p("function_id", "music_pause_click"));
    }

    public final void u(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = b().p("function_id", "authorization_pop_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("authorization_status", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void u0() {
        i.O(g().p("function_id", "tuning_click"));
        i.O(f().p("function_id", "ktv_sound_panel_show"));
    }

    public final void v(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(f().p("function_id", "ktv_change_but_click").p("change_music_type", r4));
    }

    public final void v0() {
        i.O(h().p("function_id", "close_music_panel_click"));
    }

    public final void w(@Nullable String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "lastChannelId");
        K0("change_to_last_room", r2, r3);
    }

    public final void w0() {
        i.O(h().p("function_id", "drag_music_panel"));
    }

    public final void x(@Nullable String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "nextChannelId");
        K0("change_to_next_room", r2, r3);
    }

    public final void x0() {
        i.O(h().p("function_id", "big_music_panel_click"));
    }

    public final void y() {
        i.O(d().p("function_id", "charm_list_entry_click"));
    }

    public final void y0() {
        i.O(h().p("function_id", "small_music_panel_click"));
    }

    public final void z(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "musicId");
        Intrinsics.checkNotNullParameter(r5, "musicPgType");
        Intrinsics.checkNotNullParameter(r6, "resultType");
        Intrinsics.checkNotNullParameter(r7, "failReason");
        i.O(f().p("function_id", "musci_pg_mus_click").p("music_id", r4).p("music_pg_type", r5).p("result_type", r6).p("music_fail_reason", r7));
    }

    public final void z0(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = g().p("function_id", "music_panel_show");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("music_status", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }
}
