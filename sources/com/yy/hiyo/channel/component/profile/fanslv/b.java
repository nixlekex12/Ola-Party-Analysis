package com.yy.hiyo.channel.component.profile.fanslv;

import androidx.lifecycle.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    private final int a;
    private final long b;
    private final int c;

    @NotNull
    private final String d;

    @NotNull
    private final t<a> e;

    public b(int r2, long r3, int r5, @NotNull String r6, @NotNull t<a> r7) {
        Intrinsics.checkNotNullParameter(r6, "name");
        Intrinsics.checkNotNullParameter(r7, "fansGroupConfig");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final t<a> b() {
        return this.e;
    }

    public final int c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.a == r9.a) goto L12;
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
        if (Intrinsics.c(this.e, r9.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "FansGroupData(typeId=" + this.a + ", anchor=" + this.b + ", lv=" + this.c + ", name=" + this.d + ", fansGroupConfig=" + this.e + ')';
    }
}
