package com.yy.hiyo.channel.module.recommend.base.bean;

import com.inmobi.media.cg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 {
    private final double a;
    private final double b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    public c0(double r2, double r4, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r6, "city");
        Intrinsics.checkNotNullParameter(r7, "country");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    public final double c() {
        return this.b;
    }

    public final double d() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c0) == true) goto L8;
        return false;
    L8:
        c0 r9 = (c0) r8;
        if (Double.compare(this.a, r9.a) == 0) goto L12;
        return false;
    L12:
        if (Double.compare(this.b, r9.b) == 0) goto L15;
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
        return (((((cg.a(this.a) * 31) + cg.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationBean(longitude=" + this.a + ", latitude=" + this.b + ", city=" + this.c + ", country=" + this.d + ')';
    }
}
