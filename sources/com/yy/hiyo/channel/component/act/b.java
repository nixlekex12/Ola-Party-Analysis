package com.yy.hiyo.channel.component.act;

import com.yy.yylite.commonbase.hiido.i;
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

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void b(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "configId");
        i.O(a("60129245").p("function_id", "room_large_pendant_click").p("room_id", r4).p("active_id", r5));
    }

    public final void c(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "configId");
        i.O(a("60129245").p("function_id", "room_large_pendant_drag").p("room_id", r4).p("active_id", r5));
    }

    public final void d(@Nullable String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "configId");
        i.O(a("60129245").p("function_id", "room_large_pendant_show").p("room_id", r4).p("active_id", r5));
    }
}
