package com.yy.hiyo.game.framework.module.share;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    @NotNull
    private final com.yy.hiyo.game.service.c a;
    private boolean b;

    public h(@NotNull com.yy.hiyo.game.service.c r2) {
        Intrinsics.checkNotNullParameter(r2, "iCocosProxyService");
        this.a = r2;
    }

    public final void a(boolean r3) {
        if (r3 == false) goto L5;
        this.a.JE(CocosProxyType.singleGameRelive, "{}");
        this.b = false;
        return;
    }

    public final void b() {
        this.b = true;
    }
}
