package com.yy.hiyo.channel.module.anchorlevel.hiido;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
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

    public final void b(int r4, int r5, long r6) {
        i.O(a().p("function_id", "level_show").p("level_id", String.valueOf(r4)).p("level_show_source", String.valueOf(r5)).p("other_uid", String.valueOf(r6)));
    }

    public final void c() {
        i.O(a().p("function_id", "up_level_pop_close_click"));
    }

    public final void d(int r4) {
        i.O(a().p("function_id", "up_level_pop_show").p("level_id", String.valueOf(r4)));
    }
}
