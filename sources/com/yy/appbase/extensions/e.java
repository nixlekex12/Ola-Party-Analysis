package com.yy.appbase.extensions;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class e {
    @NotNull
    public static final com.yy.yylite.commonbase.hiido.a a(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "eventId");
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "obtain().eventId(eventId)");
        return r2;
    }

    public static final void b(@NotNull com.yy.yylite.commonbase.hiido.a r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        com.yy.yylite.commonbase.hiido.i.O(r1);
    }
}
