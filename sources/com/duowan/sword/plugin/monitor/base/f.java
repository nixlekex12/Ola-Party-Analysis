package com.duowan.sword.plugin.monitor.base;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f {
    private long a;
    private long b;
    private long c;
    private boolean d;

    public f() {
        this(0, 0, 0, false, 15, null);
    }

    public f(long r1, long r3, long r5, boolean r7) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r7;
    }

    public /* synthetic */ f(long r7, long r9, long r11, boolean r13, int r14, DefaultConstructorMarker r15) {
        long r0 = 0;
        if ((r14 & 1) == 0) goto L5;
        long r2 = 0;
    L7:
        if ((r14 & 2) == 0) goto L9;
        long r4 = 0;
    L11:
        if ((r14 & 4) != 0) goto L15;
        r0 = r11;
    L15:
        if ((r14 & 8) == 0) goto L17;
        boolean r16 = false;
    L18:
        this(r2, r4, r0, r16);
        return;
    L17:
        r16 = r13;
        goto L18
    L9:
        r4 = r9;
        goto L11
    L5:
        r2 = r7;
        goto L7
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = ((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "SysRamInfo(availMemKb=" + this.a + ", totalMemKb=" + this.b + ", lowMemThresholdKb=" + this.c + ", isLowMemory=" + this.d + ")";
    }
}
