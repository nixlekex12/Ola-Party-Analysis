package com.yy.hiyo.match_game;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    public static final d a = null;

    static {
        a = new d();
    }

    private d() {
    }

    public final void a(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_page_select_click");
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("party_match_window_source", r5));
        return;
    L5:
        r5 = "2";
        goto L6
    }

    public final void b(@NotNull String r5, boolean r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_page_match_btn_click").p("gid", r5);
        if (r6 == false) goto L5;
        String r9 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("party_match_window_source", r9).p("match_ent_type", String.valueOf(r7)));
        return;
    L5:
        r9 = "2";
        goto L6
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_page_wait_show"));
    }

    public final void d(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_game_modify_enter_click").p("gid", r5));
    }

    public final void e(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_game_modify_enter_show").p("gid", r5));
    }

    public final void f(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "result");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_page_result_show").p("match_result", r4).p("match_ent_type", String.valueOf(r5)));
    }

    public final void g(int r4) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60129082").p("function_id", "party_match_page_show").p("match_ent_type", String.valueOf(r4)));
    }
}
