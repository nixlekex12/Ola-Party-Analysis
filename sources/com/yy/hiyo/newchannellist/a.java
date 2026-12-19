package com.yy.hiyo.newchannellist;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends l {

    @NotNull
    private final String A;
    private final int B;

    @NotNull
    private final String x;

    @NotNull
    private final String y;

    @NotNull
    private final String z;

    public a(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r2, "cover");
        Intrinsics.checkNotNullParameter(r3, "uri");
        Intrinsics.checkNotNullParameter(r4, "title");
        Intrinsics.checkNotNullParameter(r5, "btnText");
        this.x = r2;
        this.y = r3;
        this.z = r4;
        this.A = r5;
        this.B = r6;
    }

    public final int G() {
        return this.B;
    }

    @NotNull
    public final String H() {
        return this.A;
    }

    @NotNull
    public final String I() {
        return this.x;
    }

    @NotNull
    public final String J() {
        return this.z;
    }

    @NotNull
    public final String K() {
        return this.y;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.x, r6.x) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.y, r6.y) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.z, r6.z) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.A, r6.A) == true) goto L21;
        return false;
    L21:
        if (this.B == r6.B) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.x.hashCode() * 31) + this.y.hashCode()) * 31) + this.z.hashCode()) * 31) + this.A.hashCode()) * 31) + this.B;
    }

    @NotNull
    public String toString() {
        return "BannerItem(cover=" + this.x + ", uri=" + this.y + ", title=" + this.z + ", btnText=" + this.A + ", bannerId=" + this.B + ')';
    }
}
