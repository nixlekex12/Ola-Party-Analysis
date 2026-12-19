package com.yy.hiyo.bbs.bussiness.tag.square.v3.header;

import com.yy.hiyo.bbs.bussiness.tag.bean.o;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final o a;
    private final boolean b;
    private final boolean c;

    @NotNull
    private final e d;

    public a(@NotNull o r2, boolean r3, boolean r4, @NotNull e r5) {
        Intrinsics.checkNotNullParameter(r2, "hotTag");
        Intrinsics.checkNotNullParameter(r5, "tagTabBean");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.b;
    }

    @NotNull
    public final o c() {
        return this.a;
    }

    @NotNull
    public final e d() {
        return this.d;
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
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = 1;
        ?? r3 = r1;
        if (r1 == false) goto L5;
        r3 = 1;
    L5:
        int r4 = (r0 + r3) * 31;
        boolean r5 = this.c;
        if (r5 == true) goto L10;
        r2 = r5;
    L10:
        return ((r4 + r2) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "HeadData(hotTag=" + this.a + ", hasWeMeet=" + this.b + ", hasDiscoverPeople=" + this.c + ", tagTabBean=" + this.d + ')';
    }
}
