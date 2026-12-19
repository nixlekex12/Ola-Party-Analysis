package com.yy.game.main.model.officialmsg;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    public static final e a = null;

    static {
        a = new e();
    }

    private e() {
    }

    public final void a(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035553").p("function_id", "order_pop_show").p("gid", r4).p("trigger_type", String.valueOf(r5)));
    }

    public final void b(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035553").p("function_id", "follow_click").p("gid", r4).p("trigger_type", String.valueOf(r5)));
    }

    public final void c(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20035553").p("function_id", "no_follow_click").p("gid", r4).p("trigger_type", String.valueOf(r5)));
    }
}
