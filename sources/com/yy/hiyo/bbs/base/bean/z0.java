package com.yy.hiyo.bbs.base.bean;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 {

    @NotNull
    private final TagBean a;

    @Nullable
    private final BasePostInfo b;
    private final int c;

    public z0(@NotNull TagBean r2, @Nullable BasePostInfo r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "tagBean");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ z0(TagBean r1, BasePostInfo r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public final int a() {
        return this.c;
    }

    @Nullable
    public final BasePostInfo b() {
        return this.b;
    }

    @NotNull
    public final TagBean c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof z0) == true) goto L8;
        return false;
    L8:
        z0 r6 = (z0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        BasePostInfo r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((r0 + r2) * 31) + this.c;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "TagWithPostDataSet(tagBean=" + this.a + ", postInfo=" + this.b + ", homeAdjustAb=" + this.c + ')';
    }
}
