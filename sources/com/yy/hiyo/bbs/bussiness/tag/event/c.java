package com.yy.hiyo.bbs.bussiness.tag.event;

import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends u {

    @NotNull
    private final e0 a;

    public c(@NotNull e0 r2) {
        Intrinsics.checkNotNullParameter(r2, "bean");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final e0 a() {
        return this.a;
    }
}
