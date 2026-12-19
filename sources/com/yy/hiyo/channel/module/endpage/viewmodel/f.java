package com.yy.hiyo.channel.module.endpage.viewmodel;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {
    private final long a;

    @NotNull
    private final List<b> b;

    @NotNull
    private final String c;

    public f(long r2, @NotNull List<b> r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "nextRewards");
        Intrinsics.checkNotNullParameter(r5, "ruleUrl");
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    @NotNull
    public final List<b> a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "StarReward(starValue=" + this.a + ", nextRewards=" + this.b + ", ruleUrl=" + this.c + ')';
    }
}
