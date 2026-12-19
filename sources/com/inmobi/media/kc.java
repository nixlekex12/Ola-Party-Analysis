package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class kc {

    @NotNull
    public final String a;

    @NotNull
    public final Class<?> b;

    public kc(@NotNull String r2, @NotNull Class<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "fieldName");
        Intrinsics.checkNotNullParameter(r3, "originClass");
        this.a = r2;
        this.b = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ kc a(kc r0, String r1, Class r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.a;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.b;
    L9:
        return r0.a(r1, r2);
    }

    @NotNull
    public final kc a(@NotNull String r2, @NotNull Class<?> r3) {
        Intrinsics.checkNotNullParameter(r2, "fieldName");
        Intrinsics.checkNotNullParameter(r3, "originClass");
        return new kc(r2, r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof kc) == true) goto L8;
        return false;
    L8:
        kc r6 = (kc) r5;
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
        return "RuleKey(fieldName=" + this.a + ", originClass=" + this.b + ')';
    }
}
