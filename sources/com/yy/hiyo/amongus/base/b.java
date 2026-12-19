package com.yy.hiyo.amongus.base;

import com.yy.base.logger.m;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public static /* synthetic */ void b(b r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.a(r1, r2);
    }

    public static /* synthetic */ void d(b r0, String r1, long r2, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L5;
        r2 = -1;
    L5:
        r0.c(r1, r2);
    }

    public final void a(@NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "function");
        Intrinsics.checkNotNullParameter(r6, "source");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", r5);
        if (Intrinsics.c(r6, "") == true) goto L5;
        r0.p("gang_up_show_source", r6);
    L5:
        m.l(com.yy.appbase.extensions.b.a(this), "report function:" + r5 + " source;" + r6, new Object[0]);
        i.O(r0);
    }

    public final void c(@NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "function");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r5);
        if (r6 == (-1)) goto L5;
        r0.p("remain_time", String.valueOf(r6));
    L5:
        m.l(com.yy.appbase.extensions.b.a(this), "reportCommon function:" + r5, new Object[0]);
        i.O(r0);
    }

    public final void e(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "source");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "gang_up_match_click").p("gang_up_click_source", r5);
        m.l(com.yy.appbase.extensions.b.a(this), "report function gang_up_match_click source;" + r5, new Object[0]);
        i.O(r0);
    }
}
