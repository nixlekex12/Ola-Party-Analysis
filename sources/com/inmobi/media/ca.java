package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ca {

    @NotNull
    public final g4 a;

    @Nullable
    public final String b;

    public ca(@NotNull g4 r2, @Nullable String r3) {
        Intrinsics.checkNotNullParameter(r2, "errorCode");
        this.a = r2;
        this.b = r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ca) == true) goto L8;
        return false;
    L8:
        ca r6 = (ca) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        String r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "NetworkError(errorCode=" + this.a + ", errorMessage=" + this.b + ')';
    }
}
