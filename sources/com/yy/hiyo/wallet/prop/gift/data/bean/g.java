package com.yy.hiyo.wallet.prop.gift.data.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class g {
    private long a;
    private int b;
    private int c;

    public g(long r1, int r3, int r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "PropLevelGiftInfo(uid=" + this.a + ", propId=" + this.b + ", propLevel=" + this.c + ')';
    }
}
