package com.yy.hiyo.newchannellist;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends l {

    @Nullable
    private a A;

    @NotNull
    private List<a> x;
    private final int y;
    private boolean z;

    public b(@NotNull List<a> r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "itemList");
        this.x = r2;
        this.y = r3;
    }

    @Nullable
    public final a G() {
        return this.A;
    }

    @NotNull
    public final List<a> H() {
        return this.x;
    }

    public final int I() {
        return this.y;
    }

    public final boolean J() {
        if (this.y > 0) goto L5;
    L7:
        return false;
    L5:
        if (this.z == true) goto L7;
        return true;
    }

    public final void K(@Nullable a r1) {
        this.A = r1;
    }

    public final void L(boolean r1) {
        this.z = r1;
    }

    public final void M(@NotNull List<a> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.x = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.x, r6.x) == true) goto L12;
        return false;
    L12:
        if (this.y == r6.y) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.x.hashCode() * 31) + this.y;
    }

    @NotNull
    public String toString() {
        return "BannerList(itemList=" + this.x + ", location=" + this.y + ')';
    }
}
