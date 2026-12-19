package com.yy.hiyo.newchannellist;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends l implements j {

    @NotNull
    private final b0 A;
    private final long B;

    @NotNull
    private final String C;

    @NotNull
    private final List<String> D;

    @NotNull
    private final List<String> E;

    @NotNull
    private final String x;

    @NotNull
    private final String y;
    private final long z;

    public n(@NotNull String r2, @NotNull String r3, long r4, @NotNull b0 r6, long r7, @NotNull String r9, @NotNull List<String> r10, @NotNull List<String> r11) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "ownerCountry");
        Intrinsics.checkNotNullParameter(r6, "recReason");
        Intrinsics.checkNotNullParameter(r9, "roomName");
        Intrinsics.checkNotNullParameter(r10, "girlsAvatars");
        Intrinsics.checkNotNullParameter(r11, "boysAvatars");
        this.x = r2;
        this.y = r3;
        this.z = r4;
        this.A = r6;
        this.B = r7;
        this.C = r9;
        this.D = r10;
        this.E = r11;
    }

    @NotNull
    public final List<String> G() {
        return this.E;
    }

    @NotNull
    public final String H() {
        return this.x;
    }

    @NotNull
    public final List<String> I() {
        return this.D;
    }

    public final long J() {
        return this.B;
    }

    @NotNull
    public final String K() {
        return this.y;
    }

    @NotNull
    public final String L() {
        return this.C;
    }

    public final long M() {
        return this.z;
    }

    @Override // com.yy.hiyo.newchannellist.j
    @NotNull
    public b0 a() {
        return this.A;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof n) == true) goto L8;
        return false;
    L8:
        n r9 = (n) r8;
        if (Intrinsics.c(this.x, r9.x) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.y, r9.y) == true) goto L15;
        return false;
    L15:
        if (this.z == r9.z) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.A, r9.A) == true) goto L21;
        return false;
    L21:
        if (this.B == r9.B) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.C, r9.C) == true) goto L27;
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
        return (((((((((((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.z)) * 31) + this.A.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.B)) * 31) + this.C.hashCode()) * 31) + this.D.hashCode()) * 31) + this.E.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiItem(cid=" + this.x + ", ownerCountry=" + this.y + ", v5labelId=" + this.z + ", recReason=" + this.A + ", memberNum=" + this.B + ", roomName=" + this.C + ", girlsAvatars=" + this.D + ", boysAvatars=" + this.E + ')';
    }
}
