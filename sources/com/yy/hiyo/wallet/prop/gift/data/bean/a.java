package com.yy.hiyo.wallet.prop.gift.data.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private final long a;
    private final boolean b;
    private final int c;

    public a(long r1, boolean r3, int r4) {
        this.a = r1;
        this.b = r3;
        this.c = r4;
    }

    public final long a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return ((r0 + r2) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "CheckGiftInfo(giftId=" + this.a + ", isVisible=" + this.b + ", position=" + this.c + ')';
    }
}
