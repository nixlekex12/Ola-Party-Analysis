package com.yy.hiyo.channel.module.recommend.friendbroadcast;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 {

    @NotNull
    public static final c0 a = null;

    static {
        a = new c0();
    }

    private c0() {
    }

    public static /* synthetic */ void b(c0 r0, String r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = "";
    L5:
        r0.a(r1, r2);
    }

    public final void a(@NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "function");
        Intrinsics.checkNotNullParameter(r5, "source");
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r4);
        if (com.yy.base.utils.r.e(r5) == true) goto L5;
        r6.p("source", r5);
    L5:
        com.yy.yylite.commonbase.hiido.i.O(r6);
    }

    public final void c(@NotNull String r3, long r4) {
        Intrinsics.checkNotNullParameter(r3, "function");
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r3).p("clicked_uid", String.valueOf(r4)));
    }
}
