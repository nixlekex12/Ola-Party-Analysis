package com.yy.hago.gamesdk.statics;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class a {
    private int a;
    private int b;
    private int c;
    private int d;
    private long e;
    private int f;
    private int g;

    public a(int r1, int r2, int r3, int r4, long r5, int r7, int r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r7;
        this.g = r8;
    }

    public final int a() {
        return this.c;
    }

    public final long b() {
        return this.e;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.g;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L5;
    L43:
        return true;
    L5:
        if ((r8 instanceof a) == false) goto L42;
        a r9 = (a) r8;
        if (this.a != r9.a) goto L9;
        boolean r1 = true;
    L10:
        if (r1 == false) goto L42;
        if (this.b != r9.b) goto L14;
        boolean r2 = true;
    L15:
        if (r2 == false) goto L42;
        if (this.c != r9.c) goto L19;
        boolean r3 = true;
    L20:
        if (r3 == false) goto L42;
        if (this.d != r9.d) goto L24;
        boolean r4 = true;
    L25:
        if (r4 == false) goto L42;
        if (this.e != r9.e) goto L29;
        boolean r5 = true;
    L30:
        if (r5 == false) goto L42;
        if (this.f != r9.f) goto L34;
        boolean r6 = true;
    L35:
        if (r6 == false) goto L42;
        if (this.g != r9.g) goto L39;
        boolean r10 = true;
    L40:
        if (r10 == false) goto L42;
    L39:
        r10 = false;
        goto L40
    L34:
        r6 = false;
        goto L35
    L29:
        r5 = false;
        goto L30
    L24:
        r4 = false;
        goto L25
    L19:
        r3 = false;
        goto L20
    L14:
        r2 = false;
        goto L15
    L9:
        r1 = false;
    L42:
        return false;
    }

    public final int f() {
        return this.a;
    }

    public final int g() {
        return this.f;
    }

    public int hashCode() {
        int r0 = ((((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31;
        long r1 = this.e;
        return ((((r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31) + this.f) * 31) + this.g;
    }

    @NotNull
    public String toString() {
        return "GameLoadData(totalFile=" + this.a + ", pkgFileCount=" + this.b + ", downFileCount=" + this.c + ", downSuccessFileCount=" + this.d + ", downFileTotalSize=" + this.e + ", isFirstLoad=" + this.f + ", nonMainPkgFileCount=" + this.g + ")";
    }
}
