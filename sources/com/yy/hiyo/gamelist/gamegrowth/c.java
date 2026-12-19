package com.yy.hiyo.gamelist.gamegrowth;

import com.yy.appbase.extensions.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    public static final void a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "functionId");
        com.yy.yylite.commonbase.hiido.a r4 = com.yy.yylite.commonbase.hiido.a.o().d("60131037").p("uid", String.valueOf(com.yy.appbase.account.b.n())).p("function_id", r3);
        Intrinsics.checkNotNullExpressionValue(r4, "obtain()\n        .eventI…function_id\", functionId)");
        e.b(r4);
    }
}
