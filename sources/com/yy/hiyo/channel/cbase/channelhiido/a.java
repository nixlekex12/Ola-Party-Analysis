package com.yy.hiyo.channel.cbase.channelhiido;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.emotion.base.customemoji.j;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.hitbymouth.PlayType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static String b;

    @NotNull
    private static String c;

    @NotNull
    private static String d;
    private static int e;
    private static boolean f;

    @NotNull
    private static String g;
    private static boolean h;

    static {
        a = new a();
        b = "";
        c = "";
        d = "";
        e = -1;
        g = "3";
    }

    private a() {
    }

    private final void B4(com.yy.yylite.commonbase.hiido.a r2, String r3) {
        i.O(r2.p("function_id", r3));
    }

    private final com.yy.yylite.commonbase.hiido.a M() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032441").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a Q() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a R() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045131").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a S() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a T() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032449").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    private final String j0(int r2) {
        if (r2 != 3) goto L5;
        return "1";
    L5:
        if (r2 != 5) goto L7;
        return "2";
    L7:
        if (r2 == 7) goto L9;
        return "0";
    L9:
        return "3";
    }

    private final void y4(String r3) {
        i.O(J().p("function_id", r3));
    }

    public final void A(@Nullable String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3).p("function_id", "gangup_lobby_gangup_play_click"));
    }

    public final void A0() {
        y4("long_but_panel_show");
    }

    public final void A1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "cp_reach_screen_show").p("room_id", b).p("game_id", b));
    }

    public final void A2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "num");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("num", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"num\", num)");
        B4(r4, "list_delete_ok_click");
    }

    public final void A3() {
        i.O(P().p("function_id", "tool_recommend_show"));
    }

    public final void A4(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_show");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("room_id", r4);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("gid", r5);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("user_role", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void A5(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("gid", r5).p("room_id", r4).p("function_id", "gangup_lobby_gangup_module_game_click"));
    }

    public final void B(int r3, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.a r6 = J().p("gid", r5).p("operate_way", String.valueOf(r3)).p("operate_type", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r6, "event()\n                …, operateType.toString())");
        B4(r6, "screen_size_click");
    }

    public final void B0() {
        i.O(J().p("function_id", "mic_icon_show").p("identity", c).p("gid", d));
    }

    public final void B1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "select_guide_click").p("room_id", b).p("game_id", d));
    }

    public final void B2(@Nullable e0 r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "type");
        com.yy.yylite.commonbase.hiido.a r7 = J().p("member_join_type", r6);
        String r1 = "1";
        if (f == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("radio_model", r0);
        boolean r2 = false;
        if (r5 == null) goto L15;
        ChannelDetailInfo r9 = r5.t();
        if (r9 == null) goto L15;
        ChannelInfo r10 = r9.baseInfo;
        if (r10 == null) goto L15;
        if (r10.joinMode != 2) goto L15;
        r2 = true;
    L15:
        if (r2 == true) goto L18;
        r1 = "2";
    L18:
        com.yy.yylite.commonbase.hiido.a r11 = r8.p("join_approve", r1);
        Intrinsics.checkNotNullExpressionValue(r11, "event().put(\"member_join…   \"2\"\n                })");
        B4(r11, "member_join_click");
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public final void B3() {
        i.O(M().p("function_id", "notice_enter_click"));
    }

    public final void B5(@Nullable String r3, boolean r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3);
        if (r4 == true) goto L5;
        String r7 = "1";
    L8:
        i.O(r6.p("play_source", r7).p("function_id", "gangup_lobby_gangup_module_page_show"));
        return;
    L5:
        if (r5 == true) goto L7;
        r7 = "2";
        goto L8
    L7:
        r7 = "3";
        goto L8
    }

    public final void C(@Nullable String r4, @NotNull String r5, int r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r4).p("gid", r5).p("card_id", r7).p("num", String.valueOf(r6)).p("function_id", "gangup_lobby_gangup_card_complete_click"));
    }

    public final void C0() {
        i.O(J().p("function_id", "room_more_icon").p("identity", c).p("gid", d));
    }

    public final void C1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "select_guide_show").p("room_id", b).p("game_id", d));
    }

    public final void C2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("member_join_type", r3);
        if (f == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r5 = r4.p("radio_model", r0);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"member_join…sVideoMode) \"1\" else \"2\")");
        B4(r5, "member_join_click");
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public final void C3() {
        i.O(P().p("function_id", "strategy_activity_click"));
    }

    public final void C4(@Nullable String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_description_set_click").p("room_id", b).p("user_role", r4));
    }

    public final void C5() {
        i.O(J().p("function_id", "room_number_show").p("identity", c).p("gid", d));
    }

    public final void D() {
        i.O(J().p("function_id", "cp_type_click"));
    }

    public final void D0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gangup_lobby_gangup_more_click"));
    }

    public final void D1() {
        y4("set_delete_click");
    }

    public final void D2(@Nullable e0 r7) {
        com.yy.yylite.commonbase.hiido.a r0 = J();     // Catch: Exception -> L29
        if (r7 == null) goto L7;
        EnterParam r2 = r7.v();     // Catch: Exception -> L29
        if (r2 == null) goto L7;
        String r3 = r2.joinMemberFrom;     // Catch: Exception -> L29
    L8:
        if (r3 != null) goto L10;
        r3 = "0";
    L10:
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("member_join_type", r3);     // Catch: Exception -> L29
        String r4 = "1";
        if (f == false) goto L14;
        String r5 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("radio_model", r5);     // Catch: Exception -> L29
        boolean r8 = false;
        if (r7 == null) goto L24;
        ChannelDetailInfo r9 = r7.t();     // Catch: Exception -> L29
        if (r9 == null) goto L24;
        ChannelInfo r10 = r9.baseInfo;     // Catch: Exception -> L29
        if (r10 == null) goto L24;
        if (r10.joinMode != 2) goto L24;
        r8 = true;
    L24:
        if (r8 == true) goto L27;
        r4 = "2";
    L27:
        com.yy.yylite.commonbase.hiido.a r11 = r6.p("join_approve", r4);     // Catch: Exception -> L29
        Intrinsics.checkNotNullExpressionValue(r11, "event().put(\"member_join…  }\n                    )");     // Catch: Exception -> L29
        B4(r11, "member_join_show");     // Catch: Exception -> L29
        return;
    L14:
        r5 = "2";
    L7:
        r3 = null;
    L29:
        e = move-exception;
        m.e("ChannelTrack", e);
    }

    public final void D3() {
        i.O(P().p("function_id", "strategy_activity_show"));
    }

    public final void D4(@Nullable String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_description_Release_click").p("room_id", b).p("user_role", r4));
    }

    public final void D5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_move_channel_profile_show"));
    }

    public final void E(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_creategame_module_click").p("gid", r5));
    }

    public final void E0() {
        i.O(J().p("function_id", "cp_recommand_pop_click"));
    }

    public final void E1() {
        y4("delete_admin_click");
    }

    public final void E2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("member_join_type", r3);
        if (f == false) goto L5;
        String r0 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r5 = r4.p("radio_model", r0);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"member_join…sVideoMode) \"1\" else \"2\")");
        B4(r5, "member_join_show");
        return;
    L5:
        r0 = "2";
        goto L6
    }

    public final void E3() {
        com.yy.yylite.commonbase.hiido.a r0 = J();
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("mode_key", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event().put(\"mode_key\",\n…eOldRoom()) \"1\" else \"2\")");
        B4(r2, "uncompatible_show");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void E4(@Nullable String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_description_set_show").p("room_id", b).p("user_role", r4));
    }

    public final void E5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "no_move_pop_show"));
    }

    public final void F() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_creategame_module_show"));
    }

    public final void F0() {
        i.O(J().p("function_id", "cp_recommand_pop_show"));
    }

    public final void F1(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("personal_list_enter_type", r3).p("highlight", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\n           …ht\",highlight.toString())");
        B4(r5, "personal_list_enter_click");
    }

    public final void F2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "searchType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("search_status_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\n           …status_type\", searchType)");
        B4(r4, "member_list_search_click");
    }

    public final void F3() {
        y4("voice_call_click");
    }

    public final void F4(@Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r12, "sessionId");
        if (TextUtils.isEmpty(r10) == true) goto L5;
        String r0 = "h5";
    L6:
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r1 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "teamup_card_click");
        if (r2 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r13 = r2.p("room_id", r5);
        if (r13 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("gid", r6);
        if (r14 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r15 = r14.p("user_role", r7);
        if (r15 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r16 = r15.p("mic_num", r8);
        if (r16 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r17 = r16.p("source", r0);
        if (r17 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r18 = r17.p("invite_uid", r9);
        if (r18 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("activity_id", r10);
        if (r19 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r20 = r19.p("activity_id", r10);
        if (r20 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r21 = r20.p("session_id", r12);
        if (r21 == null) goto L29;
        com.yy.yylite.commonbase.hiido.a r22 = r21.p("card_id", r11);
    L30:
        i.O(r22);
        return;
    L29:
        r22 = null;
        goto L30
    L5:
        r0 = "";
        goto L6
    }

    public final void F5() {
        i.O(J().p("function_id", "usercenter_panel_click").p("identity", c).p("gid", d));
    }

    public final void G(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "partygame_createroom_go_btn_click").p("gid", r5));
    }

    public final void G0(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "tabId");
        Intrinsics.checkNotNullParameter(r5, "tabName");
        i.O(P().p("function_id", "h5_page_show").p("tab_id", r4).p("tab_name", r5).p("center_type_id", "43"));
    }

    public final void G1() {
        y4("notice_edit_click");
    }

    public final void G2() {
        y4("member_list_show");
    }

    public final void G3() {
        y4("voice_invite_click");
    }

    public final void G4(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("level_num", r3).p("function_id", "member_requiement_active_time_result"));
    }

    public final void G5() {
        i.O(J().p("function_id", "usercenter_panel_show").p("identity", c).p("gid", d));
    }

    public final void H(long r4, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enter_room_not_owner_guide_show").p("guest_uid", String.valueOf(r4)).p("room_id", r8).p("prompt_uid", String.valueOf(r6)));
    }

    public final void H0(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "tabId");
        Intrinsics.checkNotNullParameter(r5, "tabName");
        i.O(P().p("function_id", "h5_page_top_tab_click").p("tab_id", r4).p("tab_name", r5).p("center_type_id", "43"));
    }

    public final void H1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sceneType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("scene_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"scene_type\"…               sceneType)");
        B4(r4, "face_connect_face_click");
    }

    public final void H2(long r2, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r3 = L().p("fans_group_id", String.valueOf(r2)).p("fans_group_lv", String.valueOf(r4)).p("fans_group_typeid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r3, "event2().put(\n          …group_typeid\", \"$typeId\")");
        B4(r3, "mini_picture_fans_group_click");
    }

    public final void H3() {
        y4("voice_invite_ok_click");
    }

    public final void H4(int r4, int r5) {
        i.O(J().p("function_id", "message_long_press_click").p("news_long_press_type", String.valueOf(r4)).p(RemoteMessageConst.MSGTYPE, String.valueOf(r5)));
    }

    public final void H5(@Nullable String r4, @Nullable String r5, boolean r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "right_base_channel_click");
        String r1 = "1";
        if (r6 == false) goto L5;
        String r8 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r9 = r0.p("if_family", r8);
        if (r7 == false) goto L9;
        r1 = "2";
    L9:
        i.O(r9.p("Family_room_type", r1).p("room_id", r4).p("gid", r5));
        return;
    L5:
        r8 = "0";
        goto L6
    }

    public final void I(long r4, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "enter_room_owner_guide_show").p("guest_uid", String.valueOf(r4)).p("room_id", r8).p("prompt_uid", String.valueOf(r6)));
    }

    public final void I0() {
        y4("act_tab_click");
    }

    public final void I1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sceneType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("scene_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"scene_type\"…               sceneType)");
        B4(r4, "face_connect_slither");
    }

    public final void I2(long r2, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r3 = L().p("fans_group_id", String.valueOf(r2)).p("fans_group_lv", String.valueOf(r4)).p("fans_group_typeid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r3, "event2().put(\n          …group_typeid\", \"$typeId\")");
        B4(r3, "mini_picture_fans_group_show");
    }

    public final void I3() {
        y4("voice_join_click");
    }

    public final void I4(int r4) {
        i.O(J().p("function_id", "message_long_press_show").p(RemoteMessageConst.MSGTYPE, String.valueOf(r4)));
    }

    public final void I5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "right_base_party_click"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a J() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("mode", String.valueOf(e)).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    public final void J0(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_more_party_click").p("create_uid", String.valueOf(r4)).p("room_id", b).p("user_role", c));
    }

    public final void J1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "sceneType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("scene_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"scene_type\"…               sceneType)");
        B4(r4, "face_connect_show");
    }

    public final void J2() {
        y4("mini_pic_set_click");
    }

    public final void J3() {
        y4("wishlist_enter_click");
    }

    public final void J4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "member_requiement_click"));
    }

    public final void J5(@Nullable String r3, int r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3).p("micNum", String.valueOf(r4)).p("waitNum", String.valueOf(r5)).p("function_id", "row_wheat_page_show"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a K() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20035845").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    public final void K0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("admin_add_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"admin_add_t…e\",\n                type)");
        B4(r4, "admin_add_click");
    }

    public final void K1() {
        i.O(J().p("function_id", "lucky_point_detail_click"));
    }

    public final void K2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "switchType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("switch_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"switch_type…              switchType)");
        B4(r4, "set_new_control_click");
    }

    public final void K3() {
        B4(P(), "horse_game_enter_click");
    }

    public final void K4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "member_requiement_show"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a L() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    public final void L0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("admin_delete_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"admin_delet…e\",\n                type)");
        B4(r4, "admin_delete_click");
    }

    public final void L1() {
        i.O(J().p("function_id", "lucky_point_detail_page_show"));
    }

    public final void L2() {
        y4("name_edit_ok_click");
    }

    public final void L3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "uid");
        i.O(J().p("function_id", "friend_icon_pop_online_model_person_click").p("uid", r5));
    }

    public final void L4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131183").p("function_id", "mini_profile_due_reminder_click"));
    }

    public final void M0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "backGroundId");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("background_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"background_…            backGroundId)");
        B4(r4, "set_theme_click");
    }

    public final void M1() {
        i.O(J().p("function_id", "lucky_point_show"));
    }

    public final void M2(@NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "backGroundId");
        Intrinsics.checkNotNullParameter(r4, "backGroundName");
        Intrinsics.checkNotNullParameter(r5, "buySource");
        com.yy.yylite.commonbase.hiido.a r6 = J().p("background_type", r3).p("background_name", r4).p("bug_source", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"background_…(\"bug_source\", buySource)");
        B4(r6, "background_bug_click");
    }

    public final void M3() {
        i.O(J().p("function_id", "friend_icon_pop_online_model_more_click"));
    }

    public final void M4() {
        s4("face_manage_click");
        j.a.c(b, c, d);
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a N() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20032439").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    public final void N0(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = J().p("background_type", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"background_type\", \"$backGroundId\")");
        B4(r4, "enter_room_background");
    }

    public final void N1() {
        com.yy.yylite.commonbase.hiido.a r0 = L();
        if (f == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("radio_model", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event2().put(\n          …sVideoMode) \"1\" else \"2\")");
        B4(r2, "follow_back_show");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void N2(@NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r3, "backGroundId");
        Intrinsics.checkNotNullParameter(r4, "backGroundName");
        Intrinsics.checkNotNullParameter(r5, "buySource");
        Intrinsics.checkNotNullParameter(r6, "buyResult");
        com.yy.yylite.commonbase.hiido.a r7 = J().p("background_type", r3).p("background_name", r4).p("bug_source", r5).p("bug_result", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event().put(\"background_…(\"bug_result\", buyResult)");
        B4(r7, "background_bug_result");
    }

    public final void N3() {
        i.O(J().p("function_id", "friend_icon_pop_online_model_more_show"));
    }

    public final void N4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_pg_online_click"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a O() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042245").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    public final void O0(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_panel_show");
        String r1 = "0";
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("identity", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        i.O(r8.p("question_type", r1));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void O1() {
        com.yy.yylite.commonbase.hiido.a r0 = N();
        if (f == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("radio_model", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event3().put(\n          …sVideoMode) \"1\" else \"2\")");
        B4(r2, "follow_guide_click");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void O2(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "backGroundId");
        Intrinsics.checkNotNullParameter(r4, "backGroundName");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("background_type", r3).p("background_name", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"background_…nd_name\", backGroundName)");
        B4(r5, "background_enlarge_click");
    }

    public final void O3() {
        i.O(J().p("function_id", "friend_icon_pop_online_model_show"));
    }

    public final void O4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_pg_invite_click"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a P() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("user_role", c).p("gid", d);
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .ev…GID,\n                gid)");
        return r0;
    }

    public final void P0(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_endplay_click");
        String r1 = "0";
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("start_status", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        i.O(r8.p("question_type", r1));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void P1() {
        com.yy.yylite.commonbase.hiido.a r0 = N();
        if (f == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("radio_model", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event3().put(\n          …sVideoMode) \"1\" else \"2\")");
        B4(r2, "follow_guide_show");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void P2(@NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "backGroundId");
        Intrinsics.checkNotNullParameter(r4, "backGroundName");
        Intrinsics.checkNotNullParameter(r5, "buySource");
        com.yy.yylite.commonbase.hiido.a r6 = J().p("background_type", r3).p("background_name", r4).p("bug_source", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\"background_…(\"bug_source\", buySource)");
        B4(r6, "background_set_click");
    }

    public final void P3(int r4) {
        i.O(J().p("function_id", "friend_icon_pop_know_more_click").p("num", String.valueOf(r4)));
    }

    public final void P4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_pg_guest_online_click"));
    }

    public final void Q0(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_onemore_click");
        String r1 = "0";
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("start_status", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        i.O(r8.p("question_type", r1));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void Q1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "switchType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("switch_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"switch_type…              switchType)");
        B4(r4, "manage_forbid_voice_click");
    }

    public final void Q2(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "backGroundId");
        Intrinsics.checkNotNullParameter(r4, "backGroundName");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("background_type", r3).p("background_name", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"background_…nd_name\", backGroundName)");
        B4(r5, "background_zoom_out_click");
    }

    public final void Q3(int r4) {
        i.O(J().p("function_id", "friend_icon_pop_show").p("num", String.valueOf(r4)));
    }

    public final void Q4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_pg_show"));
    }

    public final void R0(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_detail_panel_show");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("question_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void R1() {
        y4("base_game_invite_click");
    }

    public final void R2() {
        y4("entrance_hourlist_click");
    }

    public final void R3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_chatroom_share_click").p("gid", r5));
    }

    public final void R4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_rotate_banner_show").p("room_id", b));
    }

    public final void S0() {
        i.O(J().p("function_id", "truthordare_choose_all_click"));
    }

    public final void S1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("game_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"game_id\", gid)");
        B4(r4, "base_invite_game_click");
    }

    public final void S2() {
        y4("entrance_hourlist_show");
    }

    public final void S3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_chatroom_share_pop").p("gid", r5));
    }

    public final void S4(long r2, int r4, long r5, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "mPickMeRound");
        com.yy.yylite.commonbase.hiido.a r3 = T().p("old_cap_uid", String.valueOf(r2)).p("old_cap_type", String.valueOf(r4)).p("new_cap_uid", String.valueOf(r5)).p("new_cap_type", String.valueOf(r7)).p("jc_id", r8);
        Intrinsics.checkNotNullExpressionValue(r3, "eventPickMeHat().put(\n  …ut(\"jc_id\", mPickMeRound)");
        B4(r3, "cap_up");
    }

    public final void T0(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "index");
        i.O(J().p("function_id", "truthordare_choose_click").p("number", r4));
    }

    public final void T1() {
        y4("game_tab_click");
    }

    public final void T2() {
        B4(J(), "my_background_click");
    }

    public final void T3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "party_chatroom_share_suc").p("gid", r5));
    }

    public final void T4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "random_dance_click"));
    }

    public final void U(@Nullable String r4, @NotNull String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r4).p("gid", r5).p("num", r6).p("function_id", "gangup_complete_window_enter_click"));
    }

    public final void U0(@NotNull String r6, boolean r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "source");
        com.yy.yylite.commonbase.hiido.a r1 = J().p("function_id", "truthordare_start_click");
        String r2 = "0";
        if (r7 == false) goto L5;
        String r9 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r10 = r1.p("start_status", r9).p("source", r6);
        if (r8 == false) goto L9;
        r2 = "1";
    L9:
        i.O(r10.p("question_type", r2));
        return;
    L5:
        r9 = "1";
        goto L6
    }

    public final void U1(@Nullable String r4) {
        i.O(R().p("function_id", "channel_tenor_emotion_click").p("emotion_url", r4).p("scene_type", "2"));
    }

    public final void U2() {
        B4(J(), "my_background_page_show");
    }

    public final void U3(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "bgType");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "party_background_back_click").p("background_type", r4));
    }

    public final void U4(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "activeId");
        Intrinsics.checkNotNullParameter(r3, "id");
        Intrinsics.checkNotNullParameter(r4, "functionId");
        Intrinsics.checkNotNullParameter(r5, "actUrl");
        com.yy.yylite.commonbase.hiido.a r6 = J().p(r3, r2).p("act_url", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(id, activeId).put(\"act_url\", actUrl)");
        B4(r6, r4);
    }

    public final void V(@Nullable String r4, @NotNull String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r4).p("gid", r5).p("num", r6).p("function_id", "gangup_complete_window_show"));
    }

    public final void V0(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_pickpop_show");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("question_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void V1() {
        i.O(R().p("function_id", "channel_tenor_enter_click").p("scene_type", "2"));
    }

    public final void V2() {
        y4("set_notice_click");
    }

    public final void V3() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "party_background_enter_click"));
    }

    public final void V4(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "activityIds");
        Intrinsics.checkNotNullParameter(r3, "functionId");
        Intrinsics.checkNotNullParameter(r4, "actId");
        Intrinsics.checkNotNullParameter(r5, "actUrl");
        com.yy.yylite.commonbase.hiido.a r6 = J().p(r4, r2).p("act_url", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(actId, activ…s).put(\"act_url\", actUrl)");
        B4(r6, r3);
    }

    public final void W() {
        com.yy.yylite.commonbase.hiido.a r0 = L().p("follow_enter_type", "33");
        Intrinsics.checkNotNullExpressionValue(r0, "event2().put(\"follow_enter_type\", \"33\")");
        B4(r0, "follow_guide_click");
    }

    public final void W0(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_animation_show");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("question_type", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void W1() {
        B4(L(), "giftwall_click");
    }

    public final void W2(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = J();
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r5 = r0.p("if_notify_partners", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"if_notify_p… (withPush) \"1\" else \"2\")");
        B4(r5, "notice_edit_ok_click");
        return;
    L5:
        r4 = "2";
        goto L6
    }

    public final void W3() {
        i.O(J().p("function_id", "personal_list_enter_show").p("identity", c).p("gid", d));
    }

    public final void W4(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = O().p("enter_source", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "event4().put(\"enter_source\", source.toString())");
        B4(r4, "robot_enter_click");
    }

    public final void X() {
        com.yy.yylite.commonbase.hiido.a r0 = L().p("follow_enter_type", "33");
        Intrinsics.checkNotNullExpressionValue(r0, "event2().put(\"follow_enter_type\", \"33\")");
        B4(r0, "follow_guide_close");
    }

    public final void X0(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_tool_endplay_click");
        String r1 = "0";
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("start_status", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        i.O(r8.p("question_type", r1));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void X1(@Nullable String r4, @Nullable String r5) {
        i.O(Q().p("function_id", "chat_click").p("chat_enter", "1").p("channel_id", r4).p("plugin_id", r5));
    }

    public final void X2() {
        i.O(M().p("function_id", "notice_enter_show"));
    }

    public final void X3() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "proximity_cue_show_say_hello"));
    }

    public final void X4() {
        y4("channel_details_copy_click");
    }

    public final void Y() {
        com.yy.yylite.commonbase.hiido.a r0 = L().p("follow_enter_type", "33");
        Intrinsics.checkNotNullExpressionValue(r0, "event2().put(\"follow_enter_type\", \"33\")");
        B4(r0, "follow_guide_show");
    }

    public final void Y0(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_progress_click");
        String r1 = "0";
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("identity", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        i.O(r8.p("question_type", r1));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void Y1(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "mPickMeRound");
        com.yy.yylite.commonbase.hiido.a r4 = T().p("jc_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "eventPickMeHat().put(\"jc…            mPickMeRound)");
        B4(r4, "cap_screen_rule_click");
    }

    public final void Y2() {
        y4("picture_album_click");
    }

    public final void Y3() {
        i.O(J().p("function_id", "public_speak_click").p("identity", c).p("gid", d));
    }

    public final void Y4(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "type");
        Intrinsics.checkNotNullParameter(r5, UserInfoKS.kvo_scene);
        g = r5;
        i.O(J().p("function_id", "channel_share_click").p("channel_share_type", r4).p("share_location", r5));
    }

    public final void Z(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r4, "actUrl");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("float_id", r3).p("act_url", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"float_id\", …d).put(\"act_url\", actUrl)");
        B4(r5, "float_click");
    }

    public final void Z0(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "truthordare_progress_show");
        String r1 = "0";
        if (r5 == false) goto L5;
        String r7 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("identity", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        i.O(r8.p("question_type", r1));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void Z1(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "medal_enter_click").p("room_id", r4).p("medal_enter_source", String.valueOf(r5)).p("other_uid", String.valueOf(r6)));
    }

    public final void Z2(boolean r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "plus_click");
        if (r4 == false) goto L5;
        String r6 = "0";
    L6:
        i.O(r0.p("red_point", r6).p("red num", String.valueOf(r5)));
        return;
    L5:
        r6 = "1";
        goto L6
    }

    public final void Z3() {
        i.O(J().p("function_id", "public_speak_show").p("identity", c).p("gid", d));
    }

    public final void Z4(@Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r0 == null) goto L15;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_card_show");
        if (r1 == null) goto L15;
        com.yy.yylite.commonbase.hiido.a r9 = r1.p("room_id", r4);
        if (r9 == null) goto L15;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("gid", r5);
        if (r10 == null) goto L15;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("user_role", r6);
        if (r11 == null) goto L15;
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("mic_num", r7);
        if (r12 == null) goto L15;
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("invite_uid", r8);
    L16:
        i.O(r13);
        return;
    L15:
        r13 = null;
        goto L16
    }

    public final void a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("admin_add_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"admin_add_t…e\",\n                type)");
        B4(r4, "add_admin_search_click");
    }

    public final void a0(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r5, "actUrl");
        Intrinsics.checkNotNullParameter(r6, "level");
        Intrinsics.checkNotNullParameter(r7, "status");
        com.yy.yylite.commonbase.hiido.a r8 = J().p("float_id", r4).p("act_url", r5).p("level", r6).p("trigger_status", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(\"float_id\", …\"trigger_status\", status)");
        B4(r8, "float_click");
    }

    public final void a1(long r4) {
        if (r4 != 8) goto L6;
        K1();
        L1();
        return;
    L6:
        if (r4 != 4) goto L8;
        b3();
        c3();
        return;
    L8:
        n1();
        o1();
    }

    public final void a2() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_delete_pop_cancel_click"));
    }

    public final void a3() {
        y4("mini_card_pic_at_click");
    }

    public final void a4(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "giftId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131029").p("gift_id", r3).p("room_id", b).p("gid", d).p("function_id", "chat_box_gift_click"));
    }

    public final void a5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "member_requiement_spend_level_click"));
    }

    public final void b() {
        B4(J(), "add_admin_select_click");
    }

    public final void b0(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MSGID);
        com.yy.yylite.commonbase.hiido.a r4 = J().p("float_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"float_id\", msgId)");
        B4(r4, "float_close");
    }

    public final void b1() {
        i.O(J().p("function_id", "charmvalue_click"));
    }

    public final void b2() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_delete_click"));
    }

    public final void b3() {
        i.O(J().p("function_id", "receive_present_detail_click"));
    }

    public final void b4(boolean r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().p("tip_subject", (String) CommonExtensionsKt.y(r4, "2", "1")).d("20036879").p("function_id", "screen_tip_subject_click"));
    }

    public final void b5(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("active_time", r3).p("function_id", "member_requiement_spend_level_result"));
    }

    public final void c() {
        B4(J(), "add_member_search_click");
    }

    public final void c0(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r4, "actUrl");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("float_id", r3).p("act_url", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"float_id\", …d).put(\"act_url\", actUrl)");
        B4(r5, "float_show");
    }

    public final void c1() {
        i.O(J().p("function_id", "counter_choose_show"));
    }

    public final void c2() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_delete_pop_delete_click"));
    }

    public final void c3() {
        i.O(J().p("function_id", "receive_present_detail_page_show"));
    }

    public final void c4(boolean r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("tip_subject", (String) CommonExtensionsKt.y(r4, "2", "1")).p("function_id", "screen_tip_subject_show"));
    }

    public final void c5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "button_click"));
    }

    public final void d() {
        B4(J(), "add_member_search_result_click");
    }

    public final void d0(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r5, "actUrl");
        Intrinsics.checkNotNullParameter(r6, "level");
        Intrinsics.checkNotNullParameter(r7, "status");
        com.yy.yylite.commonbase.hiido.a r8 = J().p("float_id", r4).p("act_url", r5).p("level", r6).p("trigger_status", r7);
        Intrinsics.checkNotNullExpressionValue(r8, "event().put(\"float_id\", …\"trigger_status\", status)");
        B4(r8, "float_show");
    }

    public final void d1() {
        y4("photo_click");
    }

    public final void d2() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043577").p("function_id", "mg_recall_click"));
    }

    public final void d3() {
        i.O(J().p("function_id", "receive_present_click"));
    }

    public final void d4(long r4, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "public_screen_room_bulletin_prompt_seeall").p("guest_uid", String.valueOf(r4)).p("prompt_uid", String.valueOf(r6)).p("room_id", r8));
    }

    public final void d5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "button_show"));
    }

    public final void e(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = K().p("task_enter_cartoon_type", String.valueOf(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "event1().put(\"task_enter…on_type\", \"$reportState\")");
        B4(r4, "host_task_enter_click");
    }

    public final void e0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("game_id", d).p("function_id", "mic_pass_free_gift_newbe_guide_finger_btn_click"));
    }

    public final void e1(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        String r5 = j0(r4);
        com.yy.yylite.commonbase.hiido.a r6 = S().p("gid", r3).p("game_tab_id", "3").p("challenge_mode_id", r5).p("join_game_click_type", "1");
        Intrinsics.checkNotNullExpressionValue(r6, "eventChallenge().put(\"gi…in_game_click_type\", \"1\")");
        B4(r6, "screen_join_game_click");
    }

    public final void e2(boolean r4, int r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "room_im_bubble_click");
        if (r4 == false) goto L5;
        String r7 = "0";
    L6:
        i.O(r0.p("red_point", r7).p("red num", String.valueOf(r5)).p("red im_iconshow_from", r6));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void e3(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "subId");
        i.O(J().p("function_id", "recommend_pop_click").p("play_center", r4));
    }

    public final void e4(@NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "gid");
        Intrinsics.checkNotNullParameter(r9, "otherUid");
        Intrinsics.checkNotNullParameter(r10, "activeId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "act_link_click").p("room_id", r7).p("gid", r8).p("otherUid", r9).p("activeId", r10));
    }

    public final void e5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_hot_party_show").p("room_id", b));
    }

    public final void f(@Nullable String r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3);
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        i.O(r5.p("wheat_state", r6).p("function_id", "apply_for_row_wheat"));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public final void f0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("game_id", d).p("function_id", "mic_pass_free_gift_newbe_guide_finger_btn_show"));
    }

    public final void f1(int r3) {
        com.yy.yylite.commonbase.hiido.a r4 = S().p("challenge_mode_id", j0(r3));
        Intrinsics.checkNotNullExpressionValue(r4, "eventChallenge().put(\n  …    getModeId(streakNum))");
        B4(r4, "start_challenge_click");
    }

    public final void f2(boolean r4, int r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "room_im_bubble_show");
        if (r4 == false) goto L5;
        String r7 = "0";
    L6:
        i.O(r0.p("red_point", r7).p("red num", String.valueOf(r5)).p("red im_iconshow_from", r6));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void f3(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "subId");
        i.O(J().p("function_id", "recommend_pop_show").p("play_center", r4));
    }

    public final void f4(@NotNull String r7, @NotNull String r8, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r8, "gid");
        Intrinsics.checkNotNullParameter(r9, "otherUid");
        Intrinsics.checkNotNullParameter(r10, "activeId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "act_link_show").p("room_id", r7).p("gid", r8).p("otherUid", r9).p("activeId", r10));
    }

    public final void f5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_up_tips_party_show").p("room_id", b));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("game_id", d).p("function_id", "deep_press_mic_pos"));
    }

    @NotNull
    public final String g0() {
        return b;
    }

    public final void g1() {
        com.yy.yylite.commonbase.hiido.a r0 = S().p("game_tab_id", "3");
        Intrinsics.checkNotNullExpressionValue(r0, "eventChallenge().put(\n  …      \"game_tab_id\", \"3\")");
        B4(r0, "base_invite_game_click");
    }

    public final void g2(boolean r4, int r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "room_im_icon_click");
        if (r4 == false) goto L5;
        String r7 = "0";
    L6:
        i.O(r0.p("red_point", r7).p("red num", String.valueOf(r5)).p("red im_iconshow_from", r6));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void g3() {
        i.O(J().p("function_id", "record_click"));
    }

    public final void g4(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "id");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "act_single_click").p("action_id", r4));
    }

    public final void g5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_to_base_pop_close_click"));
    }

    public final void h() {
        i.O(J().p("function_id", "room_exit_click").p("identity", c).p("gid", d));
    }

    @NotNull
    public final String h0() {
        return g;
    }

    public final void h1(boolean r3) {
        com.yy.yylite.commonbase.hiido.a r0 = S();
        if (r3 == false) goto L5;
        String r4 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r5 = r0.p("if_first", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "eventChallenge().put(\"if…f (isFirst) \"1\" else \"2\")");
        B4(r5, "rank_card_show");
        return;
    L5:
        r4 = "2";
        goto L6
    }

    public final void h2(boolean r4, int r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "room_im_icon_show");
        if (r4 == false) goto L5;
        String r7 = "0";
    L6:
        i.O(r0.p("red_point", r7).p("red num", String.valueOf(r5)).p("red im_iconshow_from", r6));
        return;
    L5:
        r7 = "1";
        goto L6
    }

    public final void h3() {
        y4("set_report_click");
    }

    public final void h4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "act_click"));
    }

    public final void h5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_to_base_pop_no_click"));
    }

    public final void i() {
        i.O(J().p("function_id", "room_exit_show").p("identity", c).p("gid", d));
    }

    @NotNull
    public final String i0() {
        return d;
    }

    public final void i1(@NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        com.yy.yylite.commonbase.hiido.a r5 = S().p("gid", r3).p("challenge_mode_id", j0(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "eventChallenge().put(\"gi…       getModeId(modeId))");
        B4(r5, "victory_card_show");
    }

    public final void i2(@Nullable String r4) {
        i.O(J().p("function_id", "room_im_list_show").p("red im_iconshow_from", r4));
    }

    public final void i3() {
        B4(K(), "right_slither_go_full_screen");
    }

    public final void i4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "act_board_expse"));
    }

    public final void i5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_to_base_pop_show"));
    }

    public final void j(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "guess_end_click");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void j1(@NotNull String r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        com.yy.yylite.commonbase.hiido.a r6 = S().p("gid", r3).p("badge_progress", String.valueOf(r4)).p("challenge_mode_id", j0(r5));
        Intrinsics.checkNotNullExpressionValue(r6, "eventChallenge().put(\"gi…       getModeId(modeId))");
        B4(r6, "screen_challenge_card_show");
    }

    public final void j2() {
        y4("invite_member_click");
    }

    public final void j3(long r2, int r4, int r5) {
        com.yy.yylite.commonbase.hiido.a r3 = L().p("fans_group_id", String.valueOf(r2)).p("fans_group_lv", String.valueOf(r4)).p("fans_group_typeid", String.valueOf(r5));
        Intrinsics.checkNotNullExpressionValue(r3, "event2().put(\n          …group_typeid\", \"$typeId\")");
        B4(r3, "screen_fans_group_click");
    }

    public final void j4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "member_requiement_active_time_click"));
    }

    public final void j5() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "voice_to_base_pop_yes_click"));
    }

    public final void k(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "guess_onemore_click");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    @NotNull
    public final String k0() {
        return c;
    }

    public final void k1() {
        y4("change_seat_click");
    }

    public final void k2() {
        y4("invite_member_enter_click");
    }

    public final void k3(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gameId");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("game_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"game_id\", gameId)");
        B4(r4, "screen_join_game_click");
    }

    public final void k4(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "robotType");
        com.yy.yylite.commonbase.hiido.a r4 = O().p("robot_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event4().put(\"robot_type\", robotType)");
        B4(r4, "robot_add_click");
    }

    public final void k5(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        Intrinsics.checkNotNullParameter(r5, "actUrl");
        i.O(J().p("function_id", "screen_act_remind_click").p("active_id", r4).p("act_url", r5));
    }

    public final void l() {
        i.O(J().p("function_id", "guess_guide_pop_show"));
    }

    public final void l0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gift_button_show").p("room_id", b).p("gid", d));
    }

    public final void l1() {
        y4("set_manage_click");
    }

    public final void l2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "switchType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("switch_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"switch_type…              switchType)");
        B4(r4, "manage_join_apply_click");
    }

    public final void l3(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "gameId");
        Intrinsics.checkNotNullParameter(r4, "resultCode");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("game_id", r3).p("join_game_result_back", r4);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"game_id\",\n …result_back\", resultCode)");
        B4(r5, "screen_join_game_click_result_back");
    }

    public final void l4(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "enter");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "channel_profile_enter_click").p("room_id", b).p("gid", d).p("channel_profile_enter", r4).p("user_role", c));
    }

    public final void l5(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        Intrinsics.checkNotNullParameter(r5, "actUrl");
        i.O(J().p("function_id", "screen_act_remind_show").p("active_id", r4).p("act_url", r5));
    }

    public final void m(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "guess_progress_click");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void m0(int r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("game_id", d).p("function_id", "mic_pos_quick_ent_panel_click").p("prop_count", String.valueOf(r5)).p("prop_id", String.valueOf(r4)));
    }

    public final void m1(@NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r4, "type");
        com.yy.yylite.commonbase.hiido.a r5 = J().p("room_privite_type", r4).p("edit_room_type", r3);
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"room_privit…t(\"edit_room_type\", from)");
        B4(r5, "room_privite_click");
    }

    public final void m2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "applyType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("apply_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"apply_type\"…               applyType)");
        B4(r4, "join_apply_click");
    }

    public final void m3() {
        y4("screen_name_click");
    }

    public final void m4(@NotNull String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "robotType");
        com.yy.yylite.commonbase.hiido.a r5 = O().p("robot_type", r3);
        if (r4 == false) goto L5;
        String r6 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r5.p("if_add", r6);
        Intrinsics.checkNotNullExpressionValue(r7, "event4().put(\"robot_type… if (added) \"1\" else \"2\")");
        B4(r7, "robot_icon_click");
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public final void m5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        b = r2;
    }

    public final void n(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "guess_progress_show");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void n0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("game_id", d).p("function_id", "mic_pos_quick_ent_panel_show"));
    }

    public final void n1() {
        i.O(J().p("function_id", "charmvalue_detail_click"));
    }

    public final void n2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "result");
        com.yy.yylite.commonbase.hiido.a r4 = N().p("join_channel_result", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event3().put(\"join_channel_result\", result)");
        B4(r4, "join_channel_guide_click");
    }

    public final void n3(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "searchType");
        Intrinsics.checkNotNullParameter(r5, "num");
        com.yy.yylite.commonbase.hiido.a r6 = J().p("search_status_type", r4).p("num", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "event().put(\n           …archType).put(\"num\", num)");
        B4(r6, "search_result_select_click");
    }

    public final void n4(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_close_click");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("room_id", r4);
        if (r6 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L8:
        i.O(r7);
        return;
    L7:
        r7 = null;
        goto L8
    }

    public final void n5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        g = r2;
    }

    public final void o(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "bomb_result_panel_show_au");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void o0(@Nullable String r4, @NotNull String r5, int r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r4).p("gid", r5).p("card_id", r7).p("num", String.valueOf(r6)).p("function_id", "gangup_lobby_gangup_card_join_click"));
    }

    public final void o1() {
        i.O(J().p("function_id", "charmvalue_detail_page_show"));
    }

    public final void o2() {
        B4(N(), "join_channel_guide_show");
    }

    public final void o3(long r2) {
        com.yy.yylite.commonbase.hiido.a r3 = N().p("follow_uid", String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, "event3().put(\"follow_uid\", \"$followUid\")");
        B4(r3, "seat_follow_guide_show");
    }

    public final void o4() {
        s4("face_save_tab_click");
    }

    public final void o5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        d = r2;
    }

    public final void p(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "bomb_result_panel_show_host");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void p0(@Nullable String r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("wheat_state", r5).p("room_id", r3).p("function_id", "apply_for_row_wheat_succ"));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void p1(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(J().p("function_id", "choose_game_click").p("gid", r5));
    }

    public final void p2(@Nullable Integer r3, @Nullable Long r4) {
        com.yy.yylite.commonbase.hiido.a r5 = J().p("gift_uid", String.valueOf(r3)).p("recipient_uid", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r5, "event().put(\"gift_uid\",\n…(\"recipient_uid\", \"$uid\")");
        B4(r5, "ktv_lamp_show");
    }

    public final void p3() {
        y4("set_member_click");
    }

    public final void p4(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_disband_click");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("room_id", r4);
        if (r6 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L8:
        i.O(r7);
        return;
    L7:
        r7 = null;
        goto L8
    }

    public final void p5(boolean r1) {
        h = r1;
    }

    public final void q(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "bomb_result_show");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void q0(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ktv_mode_click").p("KTV_mode", String.valueOf(r4)));
    }

    public final void q1() {
        y4("clear_new_click");
    }

    public final void q2() {
        B4(K(), "left_slither_go_full_screen");
    }

    public final void q3() {
        com.yy.yylite.commonbase.hiido.a r0 = L();
        if (f == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("radio_model", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event2().put(\n          …sVideoMode) \"1\" else \"2\")");
        B4(r2, "share_back_show");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void q4(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_close_sure_click");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("room_id", r4);
        if (r6 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L8:
        i.O(r7);
        return;
    L7:
        r7 = null;
        goto L8
    }

    public final void q5(int r1) {
        e = r1;
    }

    public final void r(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "guess_game_pop_show_au");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void r0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ktv_control_click"));
    }

    public final void r1(long r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "userinfo_cp_click").p("room_id", b);
        if (r5 != com.yy.appbase.account.b.n()) goto L5;
        String r6 = "1";
    L6:
        i.O(r0.p("uid_status", r6).p("game_id", d));
        return;
    L5:
        r6 = "2";
        goto L6
    }

    public final void r2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "speakType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("no_speak_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"no_speak_ty…               speakType)");
        B4(r4, "no_speak_select_ok");
    }

    public final void r3() {
        com.yy.yylite.commonbase.hiido.a r0 = L();
        if (f == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("radio_model", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event2().put(\n          …sVideoMode) \"1\" else \"2\")");
        B4(r2, "speak_guide_click");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void r4(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "room_disband_sure_click");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("room_id", r4);
        if (r6 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L8:
        i.O(r7);
        return;
    L7:
        r7 = null;
        goto L8
    }

    public final void r5(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        c = r2;
    }

    public final void s(int r4) {
        com.yy.yylite.commonbase.hiido.a r0 = J().p("function_id", "guess_game_pop_show_host");
        if (r4 != PlayType.PT_NUMBER.getValue()) goto L5;
        String r5 = "0";
    L6:
        i.O(r0.p("guess_type", r5));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void s0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "ktv_control_show"));
    }

    public final void s1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "userinfo_cp_show").p("room_id", b).p("game_id", d));
    }

    public final void s2() {
        y4("manage_admin_click");
    }

    public final void s3() {
        com.yy.yylite.commonbase.hiido.a r0 = L();
        if (f == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("radio_model", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event2().put(\n          …sVideoMode) \"1\" else \"2\")");
        B4(r2, "speak_guide_show");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void s4(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "functionId");
        i.O(J().p("function_id", r3).p("scene_type", "2"));
    }

    public final void s5(boolean r1) {
        f = r1;
    }

    public final void t(@Nullable String r3) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3).p("function_id", "user_cancel_row_wheat"));
    }

    public final void t0(int r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "ktv_atmosphere_free_gift_newbe_guide_quick_ent_cg_show").p("prop_count", String.valueOf(r5)).p("prop_id", String.valueOf(r4)));
    }

    public final void t1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "answer_gift_ent_guide_click").p("room_id", b).p("game_id", d));
    }

    public final void t2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("is_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"is_type\", type)");
        B4(r4, "manage_enter_type_click");
    }

    public final void t3() {
        i.O(J().p("function_id", "start_counter_click"));
    }

    public final void t4() {
        s4("face_save_click");
    }

    public final void t5() {
        i.O(J().p("function_id", "channel_share_show").p("identity", c).p("gid", d));
    }

    public final void u() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "channel_need_ps_click"));
    }

    public final void u0(int r3, int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "ktv_sing_panel_quick_ent_show").p("prop_id", String.valueOf(r3)));
    }

    public final void u1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "answer_gift_ent_guide_show").p("room_id", b).p("game_id", d));
    }

    public final void u2() {
        y4("manage_speak_click");
    }

    public final void u3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "tool_background_click").p("gid", r5));
    }

    public final void u4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "member_rank_click"));
    }

    public final void u5(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "roomId");
        Intrinsics.checkNotNullParameter(r6, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "screen_size_show").p("room_id", r5).p("gid", r6));
    }

    public final void v() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "channel_no_ps_click"));
    }

    public final void v0(int r4, int r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("function_id", "ktv_atmosphere_free_gift_newbe_guide_quick_ent_bubble_show").p("prop_count", String.valueOf(r5)).p("prop_id", String.valueOf(r4)));
    }

    public final void v1(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "dailypay_guide_sendbtn_click").p("cp_uid", String.valueOf(r4)).p("room_id", b).p("game_id", d));
    }

    public final void v2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "speakType");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("speak_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\"speak_type\"…               speakType)");
        B4(r4, "manage_speak_sure_click");
    }

    public final void v3(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "tool_background_show").p("gid", r5));
    }

    public final void v4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "family_rank_click"));
    }

    public final void v5(@Nullable String r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        i.O(r0.p("hold_on_state", r5).p("room_id", r3).p("operated_uid", String.valueOf(com.yy.appbase.account.b.n())).p("function_id", "administrator_hold_on_to_the_mic"));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void w() {
        i.O(R().p("function_id", "channel_set_click"));
    }

    public final void w0(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "switchType");
        Intrinsics.checkNotNullParameter(r6, "site");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "city_channel_switch_click").p("room_id", r4).p("switch_type", r5).p("city_channel_switch_click_site", r6));
    }

    public final void w1(long r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "dailypay_guide_show").p("cp_uid", String.valueOf(r4)).p("room_id", b).p("game_id", d));
    }

    public final void w2() {
        y4("join_voice_enter_click");
    }

    public final void w3() {
        y4("entrance_bubble_show");
    }

    public final void w4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20043981").p("function_id", "family_level_rule_click"));
    }

    public final void w5(@Nullable String r3, boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        i.O(r0.p("remove_type", r5).p("room_id", r3).p("operated_uid", String.valueOf(com.yy.appbase.account.b.n())).p("function_id", "user_remove_to_the_mic"));
        return;
    L5:
        r5 = "1";
        goto L6
    }

    public final void x() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "set_channel_subject_enter_click"));
    }

    public final void x0() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", b).p("game_id", d).p("function_id", "mantle_long_press_mic_guide_show"));
    }

    public final void x1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "answer_floating_guide_answer_click").p("room_id", b).p("game_id", d));
    }

    public final void x2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("enter_room_per_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\n           …ter_room_per_type\", type)");
        B4(r4, "join_voice_set_click");
    }

    public final void x3(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "id");
        Intrinsics.checkNotNullParameter(r5, "subId");
        i.O(J().p("function_id", "tools_click").p("play_center", r5).p("play", r4));
    }

    public final void x4() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("30012054").p("function_id", "coin_entry_click").p("entry", "2"));
    }

    public final void x5() {
        i.O(J().p("function_id", "host_task_enter_show").p("identity", c).p("gid", d));
    }

    public final void y() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "set_channel_subject_enter_show"));
    }

    public final void y0(@Nullable String r3, int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("num", String.valueOf(r4)).p("room_id", r3).p("function_id", "gangup_lobby_gangup_list_show"));
    }

    public final void y1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "answer_floating_guide_show").p("room_id", b).p("game_id", d));
    }

    public final void y2() {
        y4("list_delete_click");
    }

    public final void y3() {
        y4("tools_panel_show");
    }

    public final void y5(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r4).p("gid", r5).p("function_id", "gangup_lobby_gangup_information_page_click"));
    }

    public final void z() {
        com.yy.yylite.commonbase.hiido.a r0 = J();
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("mode_key", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "event().put(\"mode_key\",\n…eOldRoom()) \"1\" else \"2\")");
        B4(r2, "charm_cal_but_show");
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void z0(@Nullable String r3, int r4, @Nullable String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r3).p("num", String.valueOf(r4)).p("user_role", r5).p("function_id", "gangup_lobby_gangup_module_show"));
    }

    public final void z1() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "cp_reach_screen_click").p("room_id", b).p("game_id", d));
    }

    public final void z2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "type");
        com.yy.yylite.commonbase.hiido.a r4 = J().p("member_delete_type", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event().put(\n           …ember_delete_type\", type)");
        B4(r4, "member_delete_click");
    }

    public final void z3(int r4) {
        i.O(P().p("function_id", "tool_recommend_click").p("play_center", String.valueOf(r4)));
    }

    public final void z4(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_copy_click");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("room_id", r4);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("gid", r5);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("user_role", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void z5(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("room_id", r4).p("gid", r5).p("function_id", "gangup_lobby_gangup_information_page_show"));
    }
}
