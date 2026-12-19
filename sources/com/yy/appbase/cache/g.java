package com.yy.appbase.cache;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g<Key, Value> {

    @NotNull
    private final Key a;

    @NotNull
    private final Value b;

    @NotNull
    private final Value c;

    public g(@NotNull Key r2, @NotNull Value r3, @NotNull Value r4) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "oldValue");
        Intrinsics.checkNotNullParameter(r4, "newValue");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g) == true) goto L8;
        return false;
    L8:
        g r6 = (g) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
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

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Updated(key=" + this.a + ", oldValue=" + this.b + ", newValue=" + this.c + ')';
    }
}
