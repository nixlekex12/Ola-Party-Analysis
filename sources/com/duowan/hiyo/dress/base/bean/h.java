package com.duowan.hiyo.dress.base.bean;

import com.duowan.hiyo.virtualmall.resource.CommodityItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class h {
    private final long a;

    @NotNull
    private final CommodityItem b;

    public h(long r2, @NotNull CommodityItem r4) {
        Intrinsics.checkNotNullParameter(r4, "commodity");
        this.a = r2;
        this.b = r4;
    }

    @NotNull
    public final CommodityItem a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "DressReceiveCommodityItem(price=" + this.a + ", commodity=" + this.b + ')';
    }
}
