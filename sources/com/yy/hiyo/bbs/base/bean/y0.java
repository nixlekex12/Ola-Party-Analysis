package com.yy.hiyo.bbs.base.bean;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class y0 {
    private final boolean a;

    @NotNull
    private final FromType b;

    @Nullable
    private final Function1<TagBean, Unit> c;

    public y0() {
        this(false, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public y0(boolean r2, @NotNull FromType r3, @Nullable Function1<? super TagBean, Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "fromType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ y0(boolean r1, FromType r2, Function1 r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = FromType.NONE;
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = null;
    L11:
        this(r1, r2, r3);
    }

    @Nullable
    public final Function1<TagBean, Unit> a() {
        return this.c;
    }

    @NotNull
    public final FromType b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }
}
