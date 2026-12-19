package com.duowan.hiyo.dress.innner.business.face.bean;

import androidx.privacysandbox.ads.adservices.adselection.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final long a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public a(long r2, int r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r5, "defIcon");
        Intrinsics.checkNotNullParameter(r6, "selectedIcon");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.d;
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
        return (((((b.a(this.a) * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "DressApparatusItem(id=" + this.a + ", category=" + this.b + ", defIcon=" + this.c + ", selectedIcon=" + this.d + ')';
    }
}
