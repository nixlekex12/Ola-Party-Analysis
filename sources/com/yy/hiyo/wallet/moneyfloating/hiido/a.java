package com.yy.hiyo.wallet.moneyfloating.hiido;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(EVENT_ID)");
        return r0;
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        i.O(a().p("function_id", "act_suspend_close_click").p("active_id", r4));
    }

    public final void c(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "mini_agg_click").p("active_id", r4));
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "close_min_agg_cliclk").p("active_id", r4));
    }

    public final void e(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        i.O(a().p("function_id", "act_suspend_open_click").p("active_id", r4));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "activeId");
        i.O(a().p("function_id", "act_suspend_show").p("active_id", r4));
    }
}
