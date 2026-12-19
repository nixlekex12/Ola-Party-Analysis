package com.yy.hiyo.wallet.prop.gift.ui.diy;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final com.yy.hiyo.wallet.base.revenue.gift.bean.d a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b g;

    public a(@NotNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b r8) {
        Intrinsics.checkNotNullParameter(r2, "result");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r4, "senderNick");
        Intrinsics.checkNotNullParameter(r5, "senderHeader");
        Intrinsics.checkNotNullParameter(r6, "receiverNick");
        Intrinsics.checkNotNullParameter(r7, "receiverHeader");
        Intrinsics.checkNotNullParameter(r8, "res");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.e;
    }

    @NotNull
    public final com.yy.hiyo.wallet.prop.gift.ui.diy.bean.b c() {
        return this.g;
    }

    @NotNull
    public final com.yy.hiyo.wallet.base.revenue.gift.bean.d d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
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
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    @NotNull
    public final String g() {
        return this.b;
    }

    public int hashCode() {
        return (((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiyEffectItem(result=" + this.a + ", text=" + this.b + ", senderNick=" + this.c + ", senderHeader=" + this.d + ", receiverNick=" + this.e + ", receiverHeader=" + this.f + ", res=" + this.g + ')';
    }
}
