package com.hago.android.discover.modules.match.report;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    private final com.yy.yylite.commonbase.hiido.a b(String r2) {
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "obtain().eventId(eventId)");
        return r3;
    }

    public final void a() {
        i.O(b("60131780").p("function_id", "dailypick_filter_area_popup_show"));
    }

    public final void c(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "matchType");
        Intrinsics.checkNotNullParameter(r5, "state");
        i.O(b("60131780").p("function_id", "match_tool_entrance_click").p("tool_name", r4).p("match_tool_entrance_state", r5));
    }

    public final void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "matchType");
        i.O(b("60131780").p("function_id", "match_tool_entrance_show").p("tool_name", r4));
    }

    public final void e(@NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "matchType");
        Intrinsics.checkNotNullParameter(r5, "state");
        Intrinsics.checkNotNullParameter(r6, "userState");
        i.O(b("60131780").p("function_id", "match_entry_click").p("match_type", r4).p("entry_state", r5).p("user_state", r6));
    }
}
