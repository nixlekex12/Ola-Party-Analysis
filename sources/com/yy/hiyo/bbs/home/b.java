package com.yy.hiyo.bbs.home;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    private final void f(com.yy.yylite.commonbase.hiido.a r1) {
        com.yy.yylite.commonbase.hiido.i.O(r1);
    }

    public final void a() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "discover_pg_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…N_ID, \"discover_pg_show\")");
        f(r0);
    }

    @NotNull
    public final com.yy.yylite.commonbase.hiido.a b(@Nullable String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(id)");
        return r3;
    }

    public final void c() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "discover_pg_follow_tab_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…ver_pg_follow_tab_click\")");
        f(r0);
    }

    public final void d() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "discover_pg_notice_but_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…ver_pg_notice_but_click\")");
        f(r0);
    }

    public final void e() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "discover_pg_notice_but_show");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…over_pg_notice_but_show\")");
        f(r0);
    }

    public final void g() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "discover_pg_square_tab_click");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…ver_pg_square_tab_click\")");
        f(r0);
    }

    public final void h() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "tag_enter_button_click").p("tag_square_pg_source", "10");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…_square_pg_source\", \"10\")");
        f(r0);
    }

    public final void i() {
        com.yy.yylite.commonbase.hiido.a r0 = b("20036879").p("function_id", "tag_enter_button_show").p("tag_square_pg_source", "10");
        Intrinsics.checkNotNullExpressionValue(r0, "event(\"20036879\").put(FU…_square_pg_source\", \"10\")");
        f(r0);
    }
}
