package com.duowan.sword.plugin.monitor.base;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d {

    @JvmField
    public long a;

    @JvmField
    public long b;

    @JvmField
    public long c;

    @JvmField
    public long d;

    @JvmField
    public long e;

    @JvmField
    public long f;

    @JvmField
    public long g;

    @JvmField
    public long h;

    public d() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, null);
    }

    public d(long r4, long r6, long r8, long r10, long r12, long r14, long r16, long r18) {
        this.a = r4;
        this.b = r6;
        this.c = r8;
        this.d = r10;
        this.e = r12;
        this.f = r14;
        this.g = r16;
        this.h = r18;
    }

    public /* synthetic */ d(long r19, long r21, long r23, long r25, long r27, long r29, long r31, long r33, int r35, DefaultConstructorMarker r36) {
        long r2 = 0;
        if ((r35 & 1) == 0) goto L5;
        long r4 = 0;
    L7:
        if ((r35 & 2) == 0) goto L9;
        long r6 = 0;
    L11:
        if ((r35 & 4) == 0) goto L13;
        long r8 = 0;
    L15:
        if ((r35 & 8) == 0) goto L17;
        long r10 = 0;
    L19:
        if ((r35 & 16) == 0) goto L21;
        long r12 = 0;
    L23:
        if ((r35 & 32) == 0) goto L25;
        long r14 = 0;
    L27:
        if ((r35 & 64) == 0) goto L29;
        long r16 = 0;
    L31:
        if ((r35 & TJ.FLAG_FORCESSE3) != 0) goto L34;
        r2 = r33;
    L34:
        this(r4, r6, r8, r10, r12, r14, r16, r2);
        return;
    L29:
        r16 = r31;
        goto L31
    L25:
        r14 = r29;
        goto L27
    L21:
        r12 = r27;
        goto L23
    L17:
        r10 = r25;
        goto L19
    L13:
        r8 = r23;
        goto L15
    L9:
        r6 = r21;
        goto L11
    L5:
        r4 = r19;
        goto L7
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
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
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L32;
        return false;
    L32:
        return true;
    }

    public int hashCode() {
        return (((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.g)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h);
    }

    @NotNull
    public String toString() {
        return "ProcessMemInfo(totalPssInKb=" + this.a + ", javaHeapInKb=" + this.b + ", nativeHeapInKb=" + this.c + ", code=" + this.d + ", stack=" + this.e + ", graphics=" + this.f + ", system=" + this.g + ", totalSwap=" + this.h + ")";
    }
}
