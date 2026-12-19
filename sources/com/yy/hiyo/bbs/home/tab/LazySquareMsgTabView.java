package com.yy.hiyo.bbs.home.tab;

import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class LazySquareMsgTabView extends LazySquareTabView {

    @NotNull
    private final h f;
    private final int g;

    @NotNull
    private final Object h;

    public LazySquareMsgTabView(@NotNull h r2, final int r3, @NotNull final Object r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r4, "getTabViewArg");
        super(r2, k.b(new AnonymousClass1(r3, r4)));
        this.f = r2;
        this.g = r3;
        this.h = r4;
    }
}
