package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    @NotNull
    public static final j a = null;

    static {
        a = new j();
    }

    private j() {
    }

    public final void a(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "base_game_creat_click").p("room_id", r4).p("user_role", String.valueOf(r5)));
    }

    public final void b(long r5, @NotNull String r7, int r8, @NotNull String r9, int r10) {
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "mtgame_enter_click").p("room_id", r7).p("user_role", String.valueOf(r8)).p("create_uid", String.valueOf(r5)).p("gid", r9).p("join_game_click_type", String.valueOf(r10)));
    }

    public final void c(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "base_game_invite_click").p("room_id", r4).p("user_role", String.valueOf(r5)).p("game_enter_type", String.valueOf(r6)));
    }

    public final void d(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "game_room_enter_pg_show").p("room_id", r4).p("user_role", String.valueOf(r5)).p("game_room_show_type", String.valueOf(r6)));
    }

    public final void e(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "game_room_enter_show").p("room_id", r4).p("user_role", String.valueOf(r5)));
    }

    public final void f(int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "game_tab_show").p("room_id", r5).p("user_role", String.valueOf(r6)).p("game_tab_id", String.valueOf(r4)));
    }

    public final void g(int r5, @NotNull String r6, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r6, "roomId");
        Intrinsics.checkNotNullParameter(r8, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "base_invite_game_click").p("room_id", r6).p("user_role", String.valueOf(r7)).p("game_tab_id", String.valueOf(r5)).p("gid", r8));
    }

    public final void h(long r5, @NotNull String r7, int r8, @NotNull String r9, int r10) {
        Intrinsics.checkNotNullParameter(r7, "roomId");
        Intrinsics.checkNotNullParameter(r9, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "match_game_click").p("room_id", r7).p("user_role", String.valueOf(r8)).p("create_uid", String.valueOf(r5)).p("gid", r9).p("join_game_click_type", String.valueOf(r10)));
    }

    public final void i(int r5, @NotNull String r6, int r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r6, "roomId");
        Intrinsics.checkNotNullParameter(r8, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "back_game_click").p("room_id", r6).p("user_role", String.valueOf(r7)).p("game_tab_id", String.valueOf(r5)).p("gid", r8));
    }

    public final void j(@NotNull String r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "rank_enter_click").p("room_id", r4).p("user_role", String.valueOf(r5)).p("game_rank_enter_type", String.valueOf(r6)));
    }

    public final void k(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "rank_enter_show").p("room_id", r4).p("user_role", String.valueOf(r5)));
    }

    public final void l(int r5, @NotNull String r6, int r7, int r8, @NotNull String r9, @NotNull String r10, int r11) {
        Intrinsics.checkNotNullParameter(r6, "roomId");
        Intrinsics.checkNotNullParameter(r9, "gid");
        Intrinsics.checkNotNullParameter(r10, "challengeModeId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035809").p("function_id", "screen_join_game_click").p("room_id", r6).p("user_role", String.valueOf(r7)).p("game_tab_id", String.valueOf(r5)).p("gid", r9).p("join_game_click_type", String.valueOf(r8)).p("challenge_mode_id", r10).p("challenge_game_type", String.valueOf(r11)));
    }
}
