package com.yy.hiyo.dyres.inner;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final int e;
    private final long f;

    public d(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, int r6, long r7) {
        Intrinsics.checkNotNullParameter(r2, "dir");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "md5");
        Intrinsics.checkNotNullParameter(r5, "resUrl");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.f;
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof d) == false) goto L6;
        return Intrinsics.c(this.b, ((d) r2).b);
    L6:
        return super.equals(r2);
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
