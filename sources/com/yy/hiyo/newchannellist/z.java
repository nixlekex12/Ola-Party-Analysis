package com.yy.hiyo.newchannellist;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends l implements j {
    private final long A;

    @NotNull
    private String B;
    private final long C;

    @NotNull
    private final String D;

    @NotNull
    private final String E;

    @NotNull
    private final String F;

    @NotNull
    private final b0 G;

    @NotNull
    private final String H;

    @NotNull
    private final List<e0> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private final boolean f993J;

    @NotNull
    private final String x;

    @NotNull
    private final String y;
    private final long z;

    public z(@NotNull String r12, @NotNull String r13, long r14, long r16, @NotNull String r18, long r19, @NotNull String r21, @NotNull String r22, @NotNull String r23, @NotNull b0 r24, @NotNull String r25, @NotNull List<e0> r26, boolean r27) {
        Intrinsics.checkNotNullParameter(r12, "cid");
        Intrinsics.checkNotNullParameter(r13, "ownerCountry");
        Intrinsics.checkNotNullParameter(r18, "cover");
        Intrinsics.checkNotNullParameter(r21, "roomName");
        Intrinsics.checkNotNullParameter(r22, "ownerAvatar");
        Intrinsics.checkNotNullParameter(r23, "ownerNick");
        Intrinsics.checkNotNullParameter(r24, "recReason");
        Intrinsics.checkNotNullParameter(r25, "bgSvgaUrl");
        Intrinsics.checkNotNullParameter(r26, "seatUser");
        this.x = r12;
        this.y = r13;
        this.z = r14;
        this.A = r16;
        this.B = r18;
        this.C = r19;
        this.D = r21;
        this.E = r22;
        this.F = r23;
        this.G = r24;
        this.H = r25;
        this.I = r26;
        this.f993J = r27;
    }

    @NotNull
    public final String G() {
        return this.H;
    }

    @NotNull
    public final String H() {
        return this.x;
    }

    @NotNull
    public final String I() {
        return this.B;
    }

    public final boolean J() {
        return this.f993J;
    }

    public final long K() {
        return this.C;
    }

    @NotNull
    public final String L() {
        return this.y;
    }

    @NotNull
    public final String M() {
        return this.D;
    }

    @NotNull
    public final List<e0> N() {
        return this.I;
    }

    public final long O() {
        return this.z;
    }

    public final void P(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.B = r2;
    }

    @Override // com.yy.hiyo.newchannellist.j
    @NotNull
    public b0 a() {
        return this.G;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof z) == true) goto L8;
        return false;
    L8:
        z r9 = (z) r8;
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
        if (Intrinsics.c(this.G, r9.G) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.H, r9.H) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.I, r9.I) == true) goto L45;
        return false;
    L45:
        if (this.f993J == r9.f993J) goto L47;
        return false;
    L47:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    public int hashCode() {
        int r0 = ((((((((((((((((((((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.z)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.A)) * 31) + this.B.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.C)) * 31) + this.D.hashCode()) * 31) + this.E.hashCode()) * 31) + this.F.hashCode()) * 31) + this.G.hashCode()) * 31) + this.H.hashCode()) * 31) + this.I.hashCode()) * 31;
        boolean r1 = this.f993J;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "PartyItem(cid=" + this.x + ", ownerCountry=" + this.y + ", v5labelId=" + this.z + ", owner=" + this.A + ", cover=" + this.B + ", memberNum=" + this.C + ", roomName=" + this.D + ", ownerAvatar=" + this.E + ", ownerNick=" + this.F + ", recReason=" + this.G + ", bgSvgaUrl=" + this.H + ", seatUser=" + this.I + ", customCover=" + this.f993J + ')';
    }
}
