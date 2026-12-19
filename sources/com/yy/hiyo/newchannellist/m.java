package com.yy.hiyo.newchannellist;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends l implements j, com.yy.hiyo.newchannellist.data.b {
    private final long A;

    @NotNull
    private final String B;
    private final long C;

    @NotNull
    private final String D;

    @NotNull
    private final b0 E;

    @NotNull
    private final String F;
    private final int G;
    private final boolean H;

    @NotNull
    private final String x;

    @NotNull
    private final String y;
    private final long z;

    public m(@NotNull String r2, @NotNull String r3, long r4, long r6, @NotNull String r8, long r9, @NotNull String r11, @NotNull b0 r12, @NotNull String r13, int r14, boolean r15) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "ownerCountry");
        Intrinsics.checkNotNullParameter(r8, "cover");
        Intrinsics.checkNotNullParameter(r11, "roomName");
        Intrinsics.checkNotNullParameter(r12, "recReason");
        Intrinsics.checkNotNullParameter(r13, "middleware");
        this.x = r2;
        this.y = r3;
        this.z = r4;
        this.A = r6;
        this.B = r8;
        this.C = r9;
        this.D = r11;
        this.E = r12;
        this.F = r13;
        this.G = r14;
        this.H = r15;
    }

    @NotNull
    public final String G() {
        return this.x;
    }

    @NotNull
    public final String H() {
        return this.B;
    }

    public final long I() {
        return this.C;
    }

    @NotNull
    public final String J() {
        return this.F;
    }

    public final long K() {
        return this.A;
    }

    @NotNull
    public final String L() {
        return this.y;
    }

    public final int M() {
        return this.G;
    }

    @NotNull
    public final String N() {
        return this.D;
    }

    public final long O() {
        return this.z;
    }

    @Override // com.yy.hiyo.newchannellist.j
    @NotNull
    public b0 a() {
        return this.E;
    }

    @Override // com.yy.hiyo.newchannellist.data.b
    @NotNull
    public String b() {
        return this.x;
    }

    @Override // com.yy.hiyo.newchannellist.data.b
    public boolean c() {
        return this.H;
    }

    @Override // com.yy.hiyo.newchannellist.data.b
    @NotNull
    public String d() {
        return this.F;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof m) == true) goto L8;
        return false;
    L8:
        m r9 = (m) r8;
        if (Intrinsics.c(this.x, r9.x) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.y, r9.y) == true) goto L15;
        return false;
    L15:
        if (this.z == r9.z) goto L18;
        return false;
    L18:
        if (this.A == r9.A) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.B, r9.B) == true) goto L24;
        return false;
    L24:
        if (this.C == r9.C) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.D, r9.D) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.E, r9.E) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.F, r9.F) == true) goto L36;
        return false;
    L36:
        if (this.G == r9.G) goto L39;
        return false;
    L39:
        if (this.H == r9.H) goto L41;
        return false;
    L41:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    public int hashCode() {
        int r0 = ((((((((((((((((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.z)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.A)) * 31) + this.B.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.C)) * 31) + this.D.hashCode()) * 31) + this.E.hashCode()) * 31) + this.F.hashCode()) * 31) + this.G) * 31;
        boolean r1 = this.H;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "LiveItem(cid=" + this.x + ", ownerCountry=" + this.y + ", v5labelId=" + this.z + ", owner=" + this.A + ", cover=" + this.B + ", memberNum=" + this.C + ", roomName=" + this.D + ", recReason=" + this.E + ", middleware=" + this.F + ", radioRtc=" + this.G + ", isPaidLive=" + this.H + ')';
    }
}
