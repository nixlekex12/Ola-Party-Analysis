package com.duowan.hiyo.virtualmall.resource;

import com.google.gson.annotations.SerializedName;
import commodity.CommodityType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @SerializedName("i")
    private final long a;

    @SerializedName("c")
    private final int b;

    public a(long r1, int r3) {
        this.a = r1;
        this.b = r3;
    }

    public a(long r2, @NotNull CommodityType r4) {
        Intrinsics.checkNotNullParameter(r4, "category");
        this(r2, r4.getValue());
    }

    public final int a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if (this != r8) goto L9;
        return true;
    L9:
        if ((r8 instanceof a) == true) goto L11;
        return false;
    L11:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L15;
        return false;
    L15:
        if (this.b == r9.b) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b;
    }

    @NotNull
    public String toString() {
        return "(id=" + this.a + ", category=" + this.b + ')';
    }
}
