package com.yy.hiyo.channel.component.profile.giftwall;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final List<b> d;

    public a(long r2, long r4, @NotNull String r6, @NotNull List<b> r7) {
        Intrinsics.checkNotNullParameter(r6, "jumpUrl");
        Intrinsics.checkNotNullParameter(r7, "giftWallList");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final List<b> b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final long d() {
        return this.a;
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
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "GiftWallEntranceData(litupNum=" + this.a + ", giftNum=" + this.b + ", jumpUrl=" + this.c + ", giftWallList=" + this.d + ')';
    }
}
