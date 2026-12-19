package com.yy.hiyo.channel.module.recommend.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class t0 extends n {
    private final long j;
    private final int k;
    private boolean l;

    public t0() {
        this(0, 0, false, 7, null);
    }

    public t0(long r1, int r3, boolean r4) {
        this.j = r1;
        this.k = r3;
        this.l = r4;
    }

    public /* synthetic */ t0(long r1, int r3, boolean r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = -1;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = 1;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = false;
    L11:
        this(r1, r3, r4);
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof t0) == true) goto L8;
        return false;
    L8:
        t0 r9 = (t0) r8;
        if (this.j == r9.j) goto L12;
        return false;
    L12:
        if (this.k == r9.k) goto L15;
        return false;
    L15:
        if (this.l == r9.l) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int r0 = ((androidx.privacysandbox.ads.adservices.adselection.b.a(this.j) * 31) + this.k) * 31;
        boolean r1 = this.l;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    public final boolean q() {
        return this.l;
    }

    public final int r() {
        return this.k;
    }

    public final void s(boolean r1) {
        this.l = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "PartyMasterLine(id=" + this.j + ", type=" + this.k + ", hasMore=" + this.l + ')';
    }
}
