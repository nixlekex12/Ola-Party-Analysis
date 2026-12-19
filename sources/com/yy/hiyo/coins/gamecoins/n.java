package com.yy.hiyo.coins.gamecoins;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public n() {
    }

    @NotNull
    public final com.yy.hiyo.coins.gamecoins.interfaces.d a(@NotNull Context r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "ctx");
        if (r3 == 0) goto L21;
        if (r3 == 1) goto L27;
        if (r3 == 2) goto L26;
        if (r3 == 3) goto L25;
        if (r3 == 4) goto L24;
        if (r3 == 5) goto L23;
        return new com.yy.hiyo.coins.gamecoins.view.s(r2);
    L23:
        return new com.yy.hiyo.coins.gamecoins.view.coingradeland.a(r2);
    L24:
        return new com.yy.hiyo.coins.gamecoins.view.o(r2);
    L25:
        return new com.yy.hiyo.coins.gamecoins.view.p(r2);
    L26:
        return new com.yy.hiyo.coins.gamecoins.view.q(r2);
    L27:
        return new com.yy.hiyo.coins.gamecoins.view.r(r2);
    L21:
        return new com.yy.hiyo.coins.gamecoins.view.s(r2);
    }
}
