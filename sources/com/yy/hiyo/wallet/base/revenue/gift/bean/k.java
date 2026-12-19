package com.yy.hiyo.wallet.base.revenue.gift.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    @NotNull
    private List<? extends GiftItemInfo> a;

    @NotNull
    private GiftExpandInfo b;
    private final boolean c;

    public k(@NotNull List<? extends GiftItemInfo> r2, @NotNull GiftExpandInfo r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "giftList");
        Intrinsics.checkNotNullParameter(r3, "giftExpand");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final GiftExpandInfo a() {
        return this.b;
    }

    @NotNull
    public final List<GiftItemInfo> b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(@NotNull GiftExpandInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k) == true) goto L8;
        return false;
    L8:
        k r6 = (k) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        boolean r1 = this.c;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "LoadGiftResult(giftList=" + this.a.size() + ", isFromCache=" + this.c + ')';
    }
}
