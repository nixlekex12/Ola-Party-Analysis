package com.yy.hiyo.wallet.base.vid;

import androidx.privacysandbox.ads.adservices.adselection.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public a(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "bgUrl");
        Intrinsics.checkNotNullParameter(r5, "idUrl");
        Intrinsics.checkNotNullParameter(r6, "jumpUrl");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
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
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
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
        return (((((b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "UserIDConfig(id=" + this.a + ", bgUrl=" + this.b + ", idUrl=" + this.c + ", jumpUrl=" + this.d + ')';
    }
}
