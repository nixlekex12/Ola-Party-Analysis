package com.yy.hiyo.channel.base.hiido;

import com.yy.base.env.l;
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

    private final void l(com.yy.yylite.commonbase.hiido.a r1) {
        i.O(r1);
    }

    public final void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_mic_button_leave_click").p("base_type", r4));
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_game_click").p("base_type", r4));
    }

    public final void c(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_send_message_click").p("base_type", r4));
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_share_click").p("base_type", r4));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "type");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_mic_button_click").p("base_type", r4));
    }

    public final void f() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_voice_call_put_away_click"));
    }

    public final void g() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_voice_call_slice"));
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a h() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("mode_key", "2");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_I…t(KEY_MODE, 2.toString())");
        return r0;
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a i(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "eventId");
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d(r3).p("mode_key", "2");
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(eventId…t(KEY_MODE, 2.toString())");
        return r4;
    }

    public final void j(@Nullable String r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "chat_list_click").p("chat_enter_type", r4));
    }

    public final void k(@Nullable String r4) {
        i.O(h().p("function_id", "chat_list_visit").p("room_list_type", r4));
    }

    public final void m(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (r0 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r1 = r0.p("function_id", "floatingball_show");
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

    public final void n() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        if (l.v0() == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("mode_key", r1).p("function_id", "green_room_but_click");
        Intrinsics.checkNotNullExpressionValue(r2, "obtain().eventId(EVENT_I…ION_GREEN_ROOM_BUT_CLICK)");
        l(r2);
        return;
    L5:
        r1 = "2";
        goto L6
    }

    public final void o(int r4) {
        i.O(i("20028823").p("function_id", "channel_listen_together").p("click_source", r4 + ""));
    }

    public final void p(int r4) {
        i.O(i("20028823").p("function_id", "channel_listen_together_more_click").p("click_source", r4 + ""));
    }

    public final void q(int r4) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "new_voice_click").p("new_voice_channel_source", String.valueOf(r4)));
    }

    public final void r(@Nullable String r4, @Nullable String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gocha_room_ent_click").p("room_id", r4).p("gid", r5));
    }

    public final void s(@Nullable String r4, @Nullable String r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "gocha_room_ent_show").p("room_id", r4).p("gid", r5));
    }

    public final void t(@NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "functionId");
        Intrinsics.checkNotNullParameter(r5, "pushId");
        Intrinsics.checkNotNullParameter(r6, "pushState");
        Intrinsics.checkNotNullParameter(r7, "cid");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129149").p("function_id", r4).p("push_id", r5).p("push_state", r6).p("cid", r7));
    }

    public final void u() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_voice_call_show"));
    }
}
