package com.duowan.sword.plugin.monitor.base;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @JvmField
    public long a;

    @JvmField
    public long b;

    @JvmField
    public long c;

    @JvmField
    public long d;

    @JvmField
    public float e;

    public a() {
        this(0, 0, 0, 0, 0.0f, 31, null);
    }

    public a(long r1, long r3, long r5, long r7, float r9) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
        this.e = r9;
    }

    public /* synthetic */ a(long r10, long r12, long r14, long r16, float r18, int r19, DefaultConstructorMarker r20) {
        long r1 = 0;
        if ((r19 & 1) == 0) goto L5;
        long r3 = 0;
    L7:
        if ((r19 & 2) == 0) goto L9;
        long r5 = 0;
    L11:
        if ((r19 & 4) == 0) goto L13;
        long r7 = 0;
    L15:
        if ((r19 & 8) != 0) goto L19;
        r1 = r16;
    L19:
        if ((r19 & 16) == 0) goto L21;
        float r0 = 0.0f;
    L22:
        this(r3, r5, r7, r1, r0);
        return;
    L21:
        r0 = r18;
        goto L22
    L13:
        r7 = r14;
        goto L15
    L9:
        r5 = r12;
        goto L11
    L5:
        r3 = r10;
        goto L7
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(Float.valueOf(this.e), Float.valueOf(r9.e)) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + Float.floatToIntBits(this.e);
    }

    @NotNull
    public String toString() {
        return "JavaHeap(max=" + this.a + ", total=" + this.b + ", free=" + this.c + ", used=" + this.d + ", rate=" + this.e + ")";
    }
}
