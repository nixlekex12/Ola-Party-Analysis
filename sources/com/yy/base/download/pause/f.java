package com.yy.base.download.pause;

import com.yy.base.download.pause.strategy.PauseStrategy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NotNull
    private final PauseStrategy a;

    @Nullable
    private final String b;

    public f(@NotNull PauseStrategy r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "strategy");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final PauseStrategy a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 == null) goto L8;
        Class<?> r2 = r5.getClass();
    L10:
        if (Intrinsics.c(f.class, r2) == true) goto L12;
        return false;
    L12:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.download.pause.PauseStrategyInfo");
        f r6 = (f) r5;
        if (this.a == r6.a) goto L16;
        return false;
    L16:
        if (Intrinsics.c(this.b, r6.b) == true) goto L18;
        return false;
    L18:
        return true;
    L8:
        r2 = null;
        goto L10
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }

    @NotNull
    public String toString() {
        return "PauseStrategyStateInfo(strategy=" + this.a + ", extend=" + this.b + ')';
    }
}
