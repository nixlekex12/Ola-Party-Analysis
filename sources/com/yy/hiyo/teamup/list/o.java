package com.yy.hiyo.teamup.list;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class o {

    @NotNull
    public static final o a = null;

    static {
        a = new o();
    }

    private o() {
    }

    private final com.yy.yylite.commonbase.hiido.a c() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n                .eventId(EVENT_ID)");
        return r0;
    }

    public static /* synthetic */ void m(o r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = "";
    L5:
        r0.l(r1);
    }

    public final void a(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "room_banner_click").p("banner_id", r4).p("act_url", r5));
    }

    public final void b(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "room_banner_show").p("banner_id", r4).p("act_url", r5));
    }

    public final void d() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_gid_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void e() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_gid_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void f(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_gid_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("gid", r4));
    }

    public final void g(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "gangup_lobby_module_show").p("num", String.valueOf(r4)));
    }

    public final void h() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_sex_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void i() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_sex_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void j(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = c().p("function_id", "teamup_page_filter_sex_click").p("uid", String.valueOf(com.yy.appbase.account.b.n()));
        if (r4 == false) goto L5;
        String r5 = "2";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("sex", r5));
        return;
    L5:
        r5 = "3";
        goto L6
    }

    public final void k(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_gamemode_sure_click").p("gid", r4));
    }

    public final void l(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_gamemode_click").p("gid", r4));
    }

    public final void n(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_gamemode_show").p("gid", r4));
    }

    public final void o(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_filter_enter_gamemode_reset_click").p("gid", r4));
    }

    public final void p(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_channel_clikc").p("gid", r5));
    }

    public final void q() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_show"));
    }

    public final void r(@Nullable String r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = c().p("function_id", "teamup_page_player_list_model_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("gid", r4);
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("user_if_online", r7));
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void s() {
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "teamup_page_player_list_page_show").p("uid", String.valueOf(com.yy.appbase.account.b.n())));
    }

    public final void t(@Nullable String r4, boolean r5) {
        com.yy.yylite.commonbase.hiido.a r6 = c().p("function_id", "teamup_page_player_list_model_sayhi_click").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("gid", r4);
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r6.p("user_if_online", r7));
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void u(long r4) {
        long r0 = (System.currentTimeMillis() - r4) / ((long) 1000);
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "voice_chat_list_return_click").p("stay_time", String.valueOf(r0)));
    }

    public final void v(@Nullable Boolean r4) {
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "user_task_sign_in_click").p("is_new_user", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void w(@Nullable Boolean r4) {
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(c().p("function_id", "user_task_sign_in_show").p("is_new_user", r5));
        return;
    L5:
        r5 = "0";
        goto L6
    }

    public final void x(@Nullable String r4, @Nullable String r5) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "follow_page_click").p("room_id", r4).p("gid", r5).p("list_source", "1"));
    }

    public final void y() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "follow_page_show").p("list_source", "1"));
    }
}
