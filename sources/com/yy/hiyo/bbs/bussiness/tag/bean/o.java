package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    @NotNull
    private final List<TagBean> a;

    @NotNull
    private final List<Long> b;

    @NotNull
    private final List<String> c;

    public o() {
        this(null, null, null, 7, null);
    }

    public o(@NotNull List<TagBean> r2, @NotNull List<Long> r3, @NotNull List<String> r4) {
        Intrinsics.checkNotNullParameter(r2, "tags");
        Intrinsics.checkNotNullParameter(r3, "tagJoinCountList");
        Intrinsics.checkNotNullParameter(r4, "tagJoinHeader");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ o(List r1, List r2, List r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = kotlin.collections.r.m();
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = kotlin.collections.r.m();
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = kotlin.collections.r.m();
    L11:
        this(r1, r2, r3);
    }

    @NotNull
    public final List<Long> a() {
        return this.b;
    }

    @NotNull
    public final List<String> b() {
        return this.c;
    }

    @NotNull
    public final List<TagBean> c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof o) == true) goto L8;
        return false;
    L8:
        o r6 = (o) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "HotTagsData(tags=" + this.a + ", tagJoinCountList=" + this.b + ", tagJoinHeader=" + this.c + ')';
    }
}
