package com.opensource.svgaplayer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 {
    private final boolean a;
    private final int b;
    private final float c;
    private final float d;
    private final int e;

    public a0() {
        this(false, 0, 0.0f, 0.0f, 0, 31, null);
    }

    public a0(boolean r1, int r2, float r3, float r4, int r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    public /* synthetic */ a0(boolean r4, int r5, float r6, float r7, int r8, int r9, DefaultConstructorMarker r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = true;
    L6:
        if ((r9 & 2) == 0) goto L8;
        int r11 = 10;
    L10:
        if ((r9 & 4) == 0) goto L12;
        float r0 = 0.1f;
    L14:
        if ((r9 & 8) == 0) goto L16;
        float r1 = 0.2f;
    L18:
        if ((r9 & 16) == 0) goto L20;
        int r2 = 2;
    L21:
        this(r4, r11, r0, r1, r2);
        return;
    L20:
        r2 = r8;
        goto L21
    L16:
        r1 = r7;
        goto L18
    L12:
        r0 = r6;
        goto L14
    L8:
        r11 = r5;
        goto L10
    }

    public final boolean a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.e;
    }

    public final float d() {
        return this.d;
    }

    public final float e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a0) == true) goto L8;
        return false;
    L8:
        a0 r6 = (a0) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Float.compare(this.c, r6.c) == 0) goto L18;
        return false;
    L18:
        if (Float.compare(this.d, r6.d) == 0) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((((r1 * 31) + this.b) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "SkipFrameConfig(enabled=" + this.a + ", minRate=" + this.c + ", maxRate=" + this.d + ", lowMemoryMultiplier=" + this.e + ')';
    }
}
