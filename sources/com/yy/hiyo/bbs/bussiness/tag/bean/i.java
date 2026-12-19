package com.yy.hiyo.bbs.bussiness.tag.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends com.yy.appbase.recommend.bean.d {
    private int d;

    public i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        super(r2);
    }

    public final int e() {
        return this.d;
    }

    public final void f(int r1) {
        this.d = r1;
    }
}
