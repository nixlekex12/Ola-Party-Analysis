package com.duowan.hiyo.virtualscene.dfm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    private final com.duowan.hiyo.virtualscene.base.bean.b a;

    @NotNull
    private final Function1<Integer, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull com.duowan.hiyo.virtualscene.base.bean.b r2, @NotNull Function1<? super Integer, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "startParam");
        Intrinsics.checkNotNullParameter(r3, "loadingCallback");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final Function1<Integer, Unit> a() {
        return this.b;
    }

    @NotNull
    public final com.duowan.hiyo.virtualscene.base.bean.b b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualDFMCallback(startParam=" + this.a + ", loadingCallback=" + this.b + ')';
    }
}
