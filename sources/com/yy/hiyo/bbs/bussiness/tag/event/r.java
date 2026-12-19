package com.yy.hiyo.bbs.bussiness.tag.event;

import com.yy.hiyo.bbs.base.bean.a1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends w {

    @NotNull
    private final a1 a;

    public r(@NotNull a1 r2) {
        Intrinsics.checkNotNullParameter(r2, "topic");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final a1 a() {
        return this.a;
    }
}
