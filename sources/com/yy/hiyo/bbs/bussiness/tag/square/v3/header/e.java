package com.yy.hiyo.bbs.bussiness.tag.square.v3.header;

import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    private final List<TagBean> a;

    @NotNull
    private final List<String> b;

    /* JADX WARN: Multi-variable type inference failed */
    public e() {
        Object[] r0 = 0 == true ? 1 : 0;
        this(null, r0, 3, 0 == true ? 1 : 0);
    }

    public e(@NotNull List<TagBean> r2, @NotNull List<String> r3) {
        Intrinsics.checkNotNullParameter(r2, "tags");
        Intrinsics.checkNotNullParameter(r3, "tagCovers");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ e(List r1, List r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r.m();
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = r.m();
    L8:
        this(r1, r2);
    }

    @NotNull
    public final List<String> a() {
        return this.b;
    }

    @NotNull
    public final List<TagBean> b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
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
        return "TagTabBean(tags=" + this.a + ", tagCovers=" + this.b + ')';
    }
}
