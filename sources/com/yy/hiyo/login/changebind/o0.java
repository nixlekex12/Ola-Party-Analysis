package com.yy.hiyo.login.changebind;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class o0 {

    @NotNull
    private final List<y> a;

    public o0(@NotNull List<y> r2) {
        Intrinsics.checkNotNullParameter(r2, "orders");
        this.a = r2;
    }

    @NotNull
    public final List<y> a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof o0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((o0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "StepTwoOrderInfo(orders=" + this.a + ')';
    }
}
