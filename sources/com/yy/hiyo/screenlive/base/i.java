package com.yy.hiyo.screenlive.base;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class i {

    @NotNull
    public static final i a = null;

    static {
        a = new i();
    }

    private i() {
    }

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain()\n            .eventId(EVENT_ID)");
        return r0;
    }

    public final void b(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "system_ensure_click").p("room_id", r4));
    }

    public final void c(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "system_start_show").p("room_id", r4));
    }

    public final void d(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "screen_suss_show").p("room_id", r4));
    }

    public final void e(@Nullable String r4, @Nullable String r5, @Nullable Long r6, @Nullable String r7) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "screen_watch_time").p("room_id", r4).p("screen_id", r5).p("screen_time", String.valueOf(r6)).p("screen_status", r7));
    }

    public final void f(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "start_ensure_click").p("room_id", r4));
    }

    public final void g(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "roomId");
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "start_share_show").p("room_id", r4));
    }

    public final void h(@Nullable String r4, @Nullable String r5, @Nullable Long r6) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "end_ensure").p("room_id", r4).p("screen_id", r5).p("screen_time", String.valueOf(r6)));
    }

    public final void i(@Nullable String r4) {
        com.yy.yylite.commonbase.hiido.i.O(a().p("function_id", "end_show").p("room_id", r4));
    }
}
