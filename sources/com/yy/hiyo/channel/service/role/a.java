package com.yy.hiyo.channel.service.role;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final boolean a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final List<String> c;

    public a(boolean r2, @NotNull List<String> r3, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r3, "satisfiedBarrierInfo");
        Intrinsics.checkNotNullParameter(r4, "unsatisfiedBarrierInfo");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final boolean a() {
        return this.a;
    }

    @NotNull
    public final List<String> b() {
        return this.b;
    }

    @NotNull
    public final List<String> c() {
        return this.c;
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
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((r1 * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "BarrierInfo(joinConditionOr=" + this.a + ", satisfiedBarrierInfo=" + this.b + ", unsatisfiedBarrierInfo=" + this.c + ')';
    }
}
