package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class x3 {
    public final int a;
    public final int b;
    public final float c;

    public x3(int r1, int r2, float r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public final float a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof x3) == true) goto L8;
        return false;
    L8:
        x3 r6 = (x3) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(Float.valueOf(this.c), Float.valueOf(r6.c)) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + Float.floatToIntBits(this.c);
    }

    @NotNull
    public String toString() {
        return "DisplayProperties(width=" + this.a + ", height=" + this.b + ", density=" + this.c + ')';
    }
}
