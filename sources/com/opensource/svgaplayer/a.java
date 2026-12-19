package com.opensource.svgaplayer;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private final boolean a;

    @NotNull
    private final DownSampleStrategy b;
    private final int c;
    private final boolean d;
    private final float e;
    private final int f;
    private final int g;

    public a() {
        this(false, null, 0, false, 0.0f, 0, 0, 127, null);
    }

    public a(boolean r2, @NotNull DownSampleStrategy r3, int r4, boolean r5, float r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r3, "sampleMode");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
    }

    public /* synthetic */ a(boolean r6, DownSampleStrategy r7, int r8, boolean r9, float r10, int r11, int r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 1) == 0) goto L6;
        r6 = true;
    L6:
        if ((r13 & 2) == 0) goto L8;
        r7 = DownSampleStrategy.MEMORY;
    L8:
        DownSampleStrategy r15 = r7;
        if ((r13 & 4) == 0) goto L11;
        int r0 = 4;
    L13:
        if ((r13 & 8) == 0) goto L15;
        boolean r1 = false;
    L17:
        if ((r13 & 16) == 0) goto L19;
        float r2 = 0.1f;
    L21:
        if ((r13 & 32) == 0) goto L23;
        int r3 = 100;
    L25:
        if ((r13 & 64) == 0) goto L27;
        int r4 = 100;
    L28:
        this(r6, r15, r0, r1, r2, r3, r4);
        return;
    L27:
        r4 = r12;
        goto L28
    L23:
        r3 = r11;
        goto L25
    L19:
        r2 = r10;
        goto L21
    L15:
        r1 = r9;
        goto L17
    L11:
        r0 = r8;
        goto L13
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.d;
    }

    public final int c() {
        return this.g;
    }

    public final int d() {
        return this.f;
    }

    public final int e() {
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
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Float.compare(this.e, r6.e) == 0) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (this.g == r6.g) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final DownSampleStrategy f() {
        return this.b;
    }

    public final float g() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((((r2 * 31) + this.b.hashCode()) * 31) + this.c) * 31;
        boolean r4 = this.d;
        if (r4 == true) goto L10;
        r1 = r4;
    L10:
        return ((((((r3 + r1) * 31) + Float.floatToIntBits(this.e)) * 31) + this.f) * 31) + this.g;
    }

    @NotNull
    public String toString() {
        return "DownSamplerConfig(enabled=" + this.a + ", sampleMode=" + this.b + ", maxSampleSize=" + this.c + ", forceSampleToHalf=" + this.d + ", similarThreshold=" + this.e + ", ignoreWidthThreshold=" + this.f + ", ignoreHeightThreshold=" + this.g + ')';
    }
}
