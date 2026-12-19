package com.yy.hiyo.bigface.base.data.bean;

import com.yy.appbase.data.FaceDbBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.privilegemall.PriceGear;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final List<PriceGear> c;

    @NotNull
    private final List<FaceDbBean> d;

    @NotNull
    private final String e;
    private final int f;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull String r2, @NotNull String r3, @NotNull List<PriceGear> r4, @NotNull List<? extends FaceDbBean> r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r2, "goodsId");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "priceGears");
        Intrinsics.checkNotNullParameter(r5, "emojiList");
        Intrinsics.checkNotNullParameter(r6, "version");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    @NotNull
    public final List<FaceDbBean> a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    @NotNull
    public final List<PriceGear> d() {
        return this.c;
    }

    public final int e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String f() {
        return this.e;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    @NotNull
    public String toString() {
        return "BigFaceGoodBean(goodsId=" + this.a + ", name=" + this.b + ", priceGears=" + this.c + ", emojiList=" + this.d + ", version=" + this.e + ", priceOption=" + this.f + ')';
    }
}
