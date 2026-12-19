package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.yy.hiyo.bbs.base.bean.r0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends b {

    @NotNull
    private final r0 a;

    public p(@NotNull r0 r2) {
        Intrinsics.checkNotNullParameter(r2, "room");
        this.a = r2;
    }

    @NotNull
    public final r0 a() {
        return this.a;
    }
}
