package com.duowan.hiyo.dress.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private final long a;
    private final int b;
    private final long c;

    @NotNull
    private final List<a> d;

    public j(long r2, int r4, long r5, @NotNull List<a> r7) {
        Intrinsics.checkNotNullParameter(r7, "dressList");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r7;
    }

    @NotNull
    public final List<a> a() {
        return this.d;
    }

    public final long b() {
        return this.c;
    }
}
