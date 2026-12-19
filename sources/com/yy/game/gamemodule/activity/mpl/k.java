package com.yy.game.gamemodule.activity.mpl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    public final void a(@NotNull String r5, @NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "gameRoundId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033843").p("function_id", "game_again_click").p("gid", r5).p("game_round_id", r6).p("gid_type", String.valueOf(r7)).p("game_click_result", String.valueOf(r8)));
    }

    public final void b(@NotNull String r5, @NotNull String r6, int r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        Intrinsics.checkNotNullParameter(r6, "gameRoundId");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033843").p("function_id", "game_result_show").p("gid", r5).p("game_round_id", r6).p("gid_type", String.valueOf(r7)).p("vit_num", String.valueOf(r8)).p("rupee_num", String.valueOf(r9)));
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033843").p("function_id", "no_vit_pop_show"));
    }

    public final void d() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20033843").p("function_id", "no_rupee_toast_show"));
    }
}
