package com.yy.mobile.framework.revenuesdk.payapi.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class b {

    @NotNull
    private String a;
    private long b;
    private int c;

    @NotNull
    private String d;

    @NotNull
    private String e;
    private long f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;

    @NotNull
    private String n;
    private int o;

    public b(@NotNull String r8, long r9, int r11, @NotNull String r12, @NotNull String r13, long r14, int r16, int r17, int r18, int r19, int r20, int r21, int r22, @NotNull String r23, int r24) {
        Intrinsics.checkNotNullParameter(r8, "rechargeAmount");
        Intrinsics.checkNotNullParameter(r12, "currencySymbol");
        Intrinsics.checkNotNullParameter(r13, "payChannel");
        Intrinsics.checkNotNullParameter(r23, "otherChargeOrderId");
        this.a = r8;
        this.b = r9;
        this.c = r11;
        this.d = r12;
        this.e = r13;
        this.f = r14;
        this.g = r16;
        this.h = r17;
        this.i = r18;
        this.j = r19;
        this.k = r20;
        this.l = r21;
        this.m = r22;
        this.n = r23;
        this.o = r24;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (this.j == r9.j) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L45;
        return false;
    L45:
        if (this.m == r9.m) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.n, r9.n) == true) goto L51;
        return false;
    L51:
        if (this.o == r9.o) goto L53;
        return false;
    L53:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31) + this.m) * 31) + this.n.hashCode()) * 31) + this.o;
    }

    @NotNull
    public String toString() {
        return "ChargeOrder(rechargeAmount=" + this.a + ", createTime=" + this.b + ", diamondAmount=" + this.c + ", currencySymbol=" + this.d + ", payChannel=" + this.e + ", id=" + this.f + ", status=" + this.g + ", offersType=" + this.h + ", offersRate=" + this.i + ", srcAmount=" + this.j + ", destAmount=" + this.k + ", destCurrencyType=" + this.l + ", payAmount=" + this.m + ", otherChargeOrderId=" + this.n + ", chargeConfigType=" + this.o + ')';
    }
}
