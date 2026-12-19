package com.yy.hiyo.channel.plugins.family.base;

import com.yy.base.utils.w0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class p {
    private final int a;
    private final int b;
    private final int c;
    private final float d;

    @NotNull
    private final t e;

    public p(int r2, int r3, int r4, float r5, @NotNull t r6) {
        Intrinsics.checkNotNullParameter(r6, "highLightPadding");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ p(int r7, int r8, int r9, float r10, t r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = w0.d(30);
    L5:
        float r4 = r10;
        if ((r12 & 16) == 0) goto L8;
        float r14 = 0;
        r11 = new t(w0.d(r14), w0.d(r14), w0.d(r14), w0.d(r14));
    L8:
        this(r7, r8, r9, r4, r11);
    }

    public final float a() {
        return this.d;
    }

    @NotNull
    public final t b() {
        return this.e;
    }

    public final int c() {
        return this.c;
    }

    public final int d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof p) == true) goto L8;
        return false;
    L8:
        p r6 = (p) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Float.compare(this.d, r6.d) == 0) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a * 31) + this.b) * 31) + this.c) * 31) + Float.floatToIntBits(this.d)) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "LayoutInfo(marginLeft=" + this.a + ", marginTop=" + this.b + ", highLightRadius=" + this.c + ", arrowPosDelta=" + this.d + ", highLightPadding=" + this.e + ')';
    }
}
