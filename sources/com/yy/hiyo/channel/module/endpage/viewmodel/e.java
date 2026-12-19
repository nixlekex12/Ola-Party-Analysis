package com.yy.hiyo.channel.module.endpage.viewmodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    private final long a;
    private final long b;

    @NotNull
    private final List<b> c;

    public e(long r2, long r4, @NotNull List<b> r6) {
        Intrinsics.checkNotNullParameter(r6, "rewards");
        this.a = r2;
        this.b = r4;
        this.c = r6;
    }

    public final long a() {
        return this.a;
    }

    @NotNull
    public final List<b> b() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "StarLevel(level=" + this.a + ", starTotal=" + this.b + ", rewards=" + this.c + ')';
    }
}
