package com.yy.hiyo.me.base;

import com.yy.yylite.commonbase.hiido.i;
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

    private final com.yy.yylite.commonbase.hiido.a a() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60131010");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"60131010\")");
        return r0;
    }

    private final com.yy.yylite.commonbase.hiido.a b() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20042169");
        Intrinsics.checkNotNullExpressionValue(r0, "obtain().eventId(\"20042169\")");
        return r0;
    }

    public final void c(int r4) {
        i.O(b().p("function_id", "badge_click").p("group_type", "2").p("module_id", String.valueOf(r4)));
    }

    public final void d(int r4) {
        i.O(a().p("function_id", "ME_personal_development_click").p("talent_type", String.valueOf(r4)));
    }
}
