package com.yy.hiyo.channel.module.recommend.miniradio;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class u {

    @NotNull
    public static final u a = null;

    static {
        a = new u();
    }

    private u() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("20032737").p("function_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "obtain().eventId(EVENT_I…function_id\", functionId)");
        return r4;
    }

    private final void b(com.yy.yylite.commonbase.hiido.a r1) {
        com.yy.yylite.commonbase.hiido.i.O(r1);
    }

    public final void c() {
        b(a("search_succ_refresh_click"));
    }

    public final void d(@Nullable String r3) {
        com.yy.yylite.commonbase.hiido.a r4 = a("search_succ_enter_click").p("room_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "event(\"search_succ_enter…     KEY_ROOM_ID, roomid)");
        b(r4);
    }

    public final void e() {
        b(a("search_succ_back_click"));
    }

    public final void f(long r2, long r4) {
        com.yy.yylite.commonbase.hiido.a r3 = a("search_succ_pg_show").p("begin_time", String.valueOf(r2)).p("end_time", String.valueOf(r4));
        Intrinsics.checkNotNullExpressionValue(r3, "event(\"search_succ_pg_sh…TIME, endTime.toString())");
        b(r3);
    }

    public final void g() {
        b(a("search_ing_pg_back_click"));
    }

    public final void h() {
        b(a("search_ing_show"));
    }
}
