package com.yy.hiyo.gamelist.home.adapter.module.coin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_click").p("gid", r5).p("module_id", "coin_campagin"));
    }

    public final void b(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "content_show").p("gid", r5).p("module_id", "coin_campagin"));
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "coin_animate_show"));
    }

    public final void d(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "hp_coinmall_entrance_click");
        String r1 = "1";
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("has_animate", r7);
        if (r6 == true) goto L10;
        r1 = "0";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("has_tips", r1));
        return;
    L5:
        r7 = "0";
        goto L6
    }

    public final void e(boolean r5, boolean r6) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "hp_coinmall_entrance_show");
        String r1 = "1";
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("has_animate", r7);
        if (r6 == true) goto L10;
        r1 = "0";
    L10:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("has_tips", r1));
        return;
    L5:
        r7 = "0";
        goto L6
    }
}
