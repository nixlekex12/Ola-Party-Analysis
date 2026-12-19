package com.yy.hiyo.im.base.data;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @Nullable
    private List<? extends c> a;

    @NotNull
    private ListDataState b;
    private int c;
    private boolean d;
    private boolean e;

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public e(@Nullable List<? extends c> r2, @NotNull ListDataState r3) {
        Intrinsics.checkNotNullParameter(r3, "status");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ e(List r1, ListDataState r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = ListDataState.ADD;
    L8:
        this(r1, r2);
    }

    public final int a() {
        return this.c;
    }

    @Nullable
    public final List<c> b() {
        return this.a;
    }

    @NotNull
    public final ListDataState c() {
        return this.b;
    }

    public final boolean d() {
        return this.e;
    }

    public final boolean e() {
        return this.d;
    }

    public final void f(boolean r1) {
        this.e = r1;
    }

    public final void g(@NotNull ListDataState r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
