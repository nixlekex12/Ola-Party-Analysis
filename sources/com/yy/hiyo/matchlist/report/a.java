package com.yy.hiyo.matchlist.report;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a a(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void b(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "matchType");
        i.O(a("60131780").p("function_id", "match_tool_entrance_filter_click").p("tool_name", r4));
    }

    public final void c(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "matchType");
        Intrinsics.checkNotNullParameter(r5, "gender");
        i.O(a("60131780").p("function_id", "match_tool_entrance_ok_click").p("tool_name", r4).p("gender_filter", r5));
    }
}
