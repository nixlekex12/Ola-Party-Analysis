package com.yy.hiyo.channel.cbase.module.party3d;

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

    public final void b(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "screen_expose_stay");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("game_id", r4);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("room_id", r5);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("time_stay", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void c(@NotNull String r4, @Nullable String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r6, "clickType");
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "space_room_onmic_full_popup_click");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("game_id", r5);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("room_id", r4);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("button_click", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void d(@NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "space_room_onmic_full_popup_expose");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("game_id", r5);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("room_id", r4);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void e() {
        com.yy.yylite.commonbase.hiido.a r0 = a("60131091");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "comfirm_leave_no_click");
    L6:
        i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void f() {
        com.yy.yylite.commonbase.hiido.a r0 = a("60131091");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "comfirm_leave_yes_click");
    L6:
        i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void g() {
        com.yy.yylite.commonbase.hiido.a r0 = a("60131091");
        if (r0 == null) goto L5;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "comfirm_leave_pop_show");
    L6:
        i.O(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void h(@NotNull String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "game_loaded_successfully");
        if (r1 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("game_id", r5);
        if (r8 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("room_id", r4);
        if (r9 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("gid_ver", r7);
        if (r10 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("gid_ver_old", r6);
    L14:
        i.O(r11);
        return;
    L13:
        r11 = null;
        goto L14
    }

    public final void i(@NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "loading_page_return_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("game_id", r5);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("room_id", r4);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void j(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "room_name_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("game_id", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void k(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "room_name_complete");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("game_id", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void l(@Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "public_screen_click");
        if (r1 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("room_id", r4);
        if (r8 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("game_id", r5);
        if (r9 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("member_type", r6);
        if (r10 == null) goto L13;
        com.yy.yylite.commonbase.hiido.a r11 = r10.p("screen_bnt_type", r7);
    L14:
        i.O(r11);
        return;
    L13:
        r11 = null;
        goto L14
    }

    public final void m(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a("60131091");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "room_redpoint_click");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("gid", r4);
    L8:
        i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void n(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a("60131091");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "room_redpoint_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("gid", r4);
    L8:
        i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }

    public final void o(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "photo_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("game_id", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void p(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "online_number_click");
        if (r1 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r6 = r1.p("room_id", r4);
        if (r6 == null) goto L9;
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("game_id", r5);
    L10:
        i.O(r7);
        return;
    L9:
        r7 = null;
        goto L10
    }

    public final void q(int r5, @NotNull String r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        Intrinsics.checkNotNullParameter(r7, "reward");
        com.yy.yylite.commonbase.hiido.a r1 = a("60131091");
        if (r1 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "space_upgrade_show");
        if (r2 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r3 = r2.p("gid", r6);
        if (r3 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r9 = r3.p("reward", r7);
        if (r9 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("gid", r6);
        if (r10 == null) goto L16;
        if (r8 == false) goto L14;
        String r11 = "1";
    L15:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("is_cur_lvl", r11);
    L17:
        i.O(r12);
        return;
    L14:
        r11 = "0";
    L16:
        r12 = null;
        goto L17
    }

    public final void r(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.a r1 = a("60131091");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r2 = r1.p("function_id", "space_recommed_show");
        if (r2 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r6 = r2.p("gid", r5);
    L8:
        i.O(r6);
        return;
    L7:
        r6 = null;
        goto L8
    }

    public final void s(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "set_click");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("room_id", r4);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("game_id", r5);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("member_type", r6);
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void t(@Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        com.yy.yylite.commonbase.hiido.a r2 = null;
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "dress_up_click");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("room_id", r5);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("game_id", r6);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("gid", r6);
    L12:
        i.O(r9);
        com.yy.yylite.commonbase.hiido.a r10 = a("60131092");
        if (r10 == null) goto L15;
        r2 = r10.p("function_id", "mall_entry_click");
    L15:
        i.O(r2);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void u(@NotNull String r4, @Nullable String r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "space_room_back_click");
        if (r1 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r1.p("game_id", r5);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("room_id", r4);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("guide_room_expose", String.valueOf(r6));
    L12:
        i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    public final void v(@NotNull String r4, @Nullable String r5, int r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.yylite.commonbase.hiido.a r0 = a("20028823");
        if (r0 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "seat_click");
        if (r1 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r8 = r1.p("game_id", r5);
        if (r8 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("room_id", r4);
        if (r9 == null) goto L16;
        com.yy.yylite.commonbase.hiido.a r10 = r9.p("onmic_click_num", String.valueOf(r6));
        if (r10 == null) goto L16;
        if (r7 == false) goto L14;
        String r11 = "0";
    L15:
        com.yy.yylite.commonbase.hiido.a r12 = r10.p("mic_full", r11);
    L17:
        i.O(r12);
        return;
    L14:
        r11 = "1";
    L16:
        r12 = null;
        goto L17
    }

    public final void w(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.a r0 = a("60131091");
        if (r0 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "scene_upgrade_guide_show");
        if (r1 == null) goto L7;
        com.yy.yylite.commonbase.hiido.a r5 = r1.p("gid", r4);
    L8:
        i.O(r5);
        return;
    L7:
        r5 = null;
        goto L8
    }
}
