package com.yy.hiyo.newchannellist;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends l {
    private final long A;

    @NotNull
    private final String B;
    private final long C;

    @NotNull
    private final List<String> D;

    @NotNull
    private final String E;

    @NotNull
    private final String x;

    @NotNull
    private final String y;
    private final long z;

    public f(@NotNull String r2, @NotNull String r3, long r4, long r6, @NotNull String r8, long r9, @NotNull List<String> r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "ownerCountry");
        Intrinsics.checkNotNullParameter(r8, "cover");
        Intrinsics.checkNotNullParameter(r11, "cmemberAvatar");
        Intrinsics.checkNotNullParameter(r12, "roomName");
        this.x = r2;
        this.y = r3;
        this.z = r4;
        this.A = r6;
        this.B = r8;
        this.C = r9;
        this.D = r11;
        this.E = r12;
    }

    @NotNull
    public final String G() {
        return this.x;
    }

    @NotNull
    public final List<String> H() {
        return this.D;
    }

    @NotNull
    public final String I() {
        return this.B;
    }

    public final long J() {
        return this.C;
    }

    @NotNull
    public final String K() {
        return this.y;
    }

    @NotNull
    public final String L() {
        return this.E;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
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
        if (Intrinsics.c(this.E, r9.E) == true) goto L32;
        return false;
    L32:
        return true;
    }

    public int hashCode() {
        return (((((((((((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.z)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.A)) * 31) + this.B.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.C)) * 31) + this.D.hashCode()) * 31) + this.E.hashCode();
    }

    @NotNull
    public String toString() {
        return "FamilyItem(cid=" + this.x + ", ownerCountry=" + this.y + ", v5labelId=" + this.z + ", owner=" + this.A + ", cover=" + this.B + ", memberNum=" + this.C + ", cmemberAvatar=" + this.D + ", roomName=" + this.E + ')';
    }
}
