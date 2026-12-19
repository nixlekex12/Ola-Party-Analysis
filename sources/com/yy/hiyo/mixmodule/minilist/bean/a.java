package com.yy.hiyo.mixmodule.minilist.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final int a;

    @NotNull
    private final com.yy.hiyo.mixmodule.base.minilist.a b;

    public a(int r2, @NotNull com.yy.hiyo.mixmodule.base.minilist.a r3) {
        Intrinsics.checkNotNullParameter(r3, "listener");
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final com.yy.hiyo.mixmodule.base.minilist.a b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "MiniItemData(id=" + this.a + ", listener=" + this.b + ')';
    }
}
