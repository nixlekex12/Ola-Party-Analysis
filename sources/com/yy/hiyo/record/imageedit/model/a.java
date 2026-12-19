package com.yy.hiyo.record.imageedit.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @Nullable
    private com.yy.base.image.compress.a a;

    @Nullable
    private b.C2270b b;

    public a(@Nullable com.yy.base.image.compress.a r1, @Nullable b.C2270b r2) {
        this.a = r1;
        this.b = r2;
    }

    @Nullable
    public final b.C2270b a() {
        return this.b;
    }

    @Nullable
    public final com.yy.base.image.compress.a b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        com.yy.base.image.compress.a r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = r2 * 31;
        b.C2270b r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "ClipResultData(originImgInfo=" + this.a + ", clipImgInfo=" + this.b + ')';
    }
}
