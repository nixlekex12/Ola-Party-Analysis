package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import common.Page;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class a {

    @NotNull
    private final Page a;

    @NotNull
    private final Page b;

    public a(@NotNull Page r2, @NotNull Page r3) {
        Intrinsics.checkNotNullParameter(r2, "recommendPage");
        Intrinsics.checkNotNullParameter(r3, "previewPage");
        this.a = r2;
        this.b = r3;
    }

    public static /* synthetic */ a b(a r0, Page r1, Page r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.a;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.b;
    L9:
        return r0.a(r1, r2);
    }

    @NotNull
    public final a a(@NotNull Page r2, @NotNull Page r3) {
        Intrinsics.checkNotNullParameter(r2, "recommendPage");
        Intrinsics.checkNotNullParameter(r3, "previewPage");
        return new a(r2, r3);
    }

    public final boolean c() {
        if (j.a(this.a) == false) goto L5;
    L12:
        return true;
    L5:
        if (j.a(this.b) == true) goto L12;
        if (this.a == j.c()) goto L12;
        if (this.b == j.c()) goto L12;
        return false;
    }

    @NotNull
    public final Page d() {
        return this.b;
    }

    @NotNull
    public final Page e() {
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
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "CurrentPage(recommendPage=" + j.b(this.a) + ", previewPage=" + j.b(this.b) + ", hasMore=" + c() + ')';
    }
}
