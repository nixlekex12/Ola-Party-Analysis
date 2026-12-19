package com.yy.hago.gamesdk.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class a {
    private boolean a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;
    private final int d;

    public a(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.g(r2, "path");
        Intrinsics.g(r3, "md5");
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public final int a() {
        return this.d;
    }

    public final boolean b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final void d(boolean r1) {
        this.a = r1;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L5;
    L17:
        return true;
    L5:
        if ((r5 instanceof a) == false) goto L16;
        a r6 = (a) r5;
        if (Intrinsics.c(this.b, r6.b) == false) goto L16;
        if (Intrinsics.c(this.c, r6.c) == false) goto L16;
        if (this.d != r6.d) goto L13;
        boolean r7 = true;
    L14:
        if (r7 == false) goto L16;
    L13:
        r7 = false;
    L16:
        return false;
    }

    public int hashCode() {
        String r0 = this.b;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        String r4 = this.c;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return ((r3 + r1) * 31) + this.d;
    L5:
        r2 = 0;
        goto L6
    }

    @NotNull
    public String toString() {
        return "CacheFile(path=" + this.b + ", md5=" + this.c + ", fileType=" + this.d + ")";
    }
}
