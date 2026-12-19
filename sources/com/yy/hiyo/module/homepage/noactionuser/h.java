package com.yy.hiyo.module.homepage.noactionuser;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.Social;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements b {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public h(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "distance");
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    public h(@NotNull Social r5) {
        Intrinsics.checkNotNullParameter(r5, "originData");
        Long r0 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "originData.uid");
        long r1 = r0.longValue();
        String r2 = r5.avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "originData.avatar");
        String r6 = r5.distance;
        Intrinsics.checkNotNullExpressionValue(r6, "originData.distance");
        this(r1, r2, r6);
    }

    @NotNull
    public final String a() {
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
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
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
        return "Social(uid=" + this.a + ", avatar=" + this.b + ", distance=" + this.c + ')';
    }
}
