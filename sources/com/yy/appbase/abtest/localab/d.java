package com.yy.appbase.abtest.localab;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    @NotNull
    private final LocalAB a;
    private final int b;

    public d(@NotNull LocalAB r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "ab");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final LocalAB a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    @NotNull
    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.a);
        r0.append('_');
        r0.append(this.b);
        return r0.toString();
    }
}
