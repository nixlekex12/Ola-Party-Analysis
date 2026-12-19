package com.yy.hiyo.channel.cbase.module.teamup;

import android.text.TextUtils;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        return com.yy.yylite.commonbase.hiido.a.o().d(r2);
    }

    public final void A(@Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "open_teamup_game_succ");
        if (r1 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("room_id", r4);
        if (r8 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("gid", r5);
        if (r9 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("user_role", r6);
        if (r10 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("mic_mic_numnum", r7);
    L14:
        i.O(r11);
        return;
    L13:
        r11 = null;
        goto L14
    }

    public final void B(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "game_result_screenshot_enter_click");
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

    public final void C(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "game_result_screenshot_enter_show");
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

    public final void D(@Nullable String r4, @Nullable String r5, @Nullable String r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "game_result_screenshot_switch_click");
        if (r1 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("room_id", r4);
        if (r8 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("gid", r5);
        if (r9 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("user_role", r6);
        if (r10 == null) goto L16;
        if (r7 == false) goto L14;
        String r11 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("switcht_source", r11);
    L17:
        i.O(r12);
        return;
    L14:
        r11 = "2";
    L16:
        r12 = null;
        goto L17
    }

    public final void E(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "game_result_screenshot_switch_show");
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

    public final void F(@Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "open_teamup_game_show");
        if (r1 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("room_id", r4);
        if (r8 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("gid", r5);
        if (r9 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("user_role", r6);
        if (r10 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("mic_num", r7);
    L14:
        i.O(r11);
        return;
    L13:
        r11 = null;
        goto L14
    }

    public final void G(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "team_code_click");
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

    public final void H(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "team_code_window_show");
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

    public final void I(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "team_code_send_click");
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

    public final void J(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "team_code_enter_show");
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

    public final void b(@Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r10, "sessionId");
        if (TextUtils.isEmpty(r9) == true) goto L5;
        String r0 = "h5";
    L6:
        com.yy.yylite.commonbase.hiido.a r1 = a("20028823");
        if (r1 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "open_teamup_game_click");
        if (r2 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r11 = r2.p("room_id", r5);
        if (r11 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r12 = r11.p("gid", r6);
        if (r12 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r13 = r12.p("user_role", r7);
        if (r13 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r14 = r13.p("mic_num", r8);
        if (r14 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r15 = r14.p("source", r0);
        if (r15 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r16 = r15.p("activity_id", r9);
        if (r16 == null) goto L23;
        com.yy.yylite.commonbase.hiido.a r17 = r16.p("session_id", r10);
    L24:
        i.O(r17);
        return;
    L23:
        r17 = null;
        goto L24
    L5:
        r0 = "";
        goto L6
    }

    public final void c(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "download_teamup_game_window_cancel");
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

    public final void d(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "download_teamup_game_window_sure");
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

    public final void e(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "download_teamup_game_window_show");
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

    public final void f(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "floatingball_access_request_window_show");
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

    public final void g(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "floatingball_access_request_window_reject");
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

    public final void h(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "floatingball_access_request__window_agree");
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

    public final void i(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_add_click");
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

    public final void j(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_enter_click");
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

    public final void k(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_enter_show");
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

    public final void l(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_add_confirm_click");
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

    public final void m(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_add_show");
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

    public final void n(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_list_show");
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

    public final void o(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "teamup_game_data_card_send_click");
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

    public final void p(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "base_team_up_guide_card_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void q(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "base_team_up_guide_card_show");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("gid", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void r(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_cancel_click");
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

    public final void s(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_window_cancel");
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

    public final void t(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_window_sure");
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

    public final void u(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_window_show");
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

    public final void v(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_click");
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

    public final void w(@Nullable String r4, @Nullable String r5, @Nullable String r6, boolean r7) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_sure_click");
        if (r1 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("room_id", r4);
        if (r8 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("gid", r5);
        if (r9 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("user_role", r6);
        if (r10 == null) goto L16;
        if (r7 == false) goto L14;
        String r11 = "2";
    L15:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("quickmatch_source", r11);
    L17:
        i.O(r12);
        return;
    L14:
        r11 = "1";
    L16:
        r12 = null;
        goto L17
    }

    public final void x(@Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_btn_show");
        if (r1 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("room_id", r4);
        if (r8 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("gid", r5);
        if (r9 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("user_role", r6);
        if (r10 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("room_state", r7);
    L14:
        i.O(r11);
        return;
    L13:
        r11 = null;
        goto L14
    }

    public final void y(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_edit_enter_click");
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

    public final void z(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "partygame_quickmatch_edit_enter_show");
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
}
