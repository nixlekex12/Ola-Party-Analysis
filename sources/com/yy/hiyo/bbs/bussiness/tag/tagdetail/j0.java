package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import com.yy.hiyo.bbs.base.bean.ActivityBean;
import com.yy.hiyo.bbs.base.bean.TagBean;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class j0 {
    private final long a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final TagBean c;

    @Nullable
    private final ActivityBean d;

    @NotNull
    private final List<com.yy.hiyo.bbs.bussiness.videolist.g.a> e;

    @NotNull
    private final String f;

    @Nullable
    private final List<String> g;

    @Nullable
    private final List<Integer> h;

    public j0(long r2, @NotNull List<String> r4, @NotNull TagBean r5, @Nullable ActivityBean r6, @NotNull List<com.yy.hiyo.bbs.bussiness.videolist.g.a> r7, @NotNull String r8, @Nullable List<String> r9, @Nullable List<Integer> r10) {
        Intrinsics.checkNotNullParameter(r4, "avatarList");
        Intrinsics.checkNotNullParameter(r5, "tagBean");
        Intrinsics.checkNotNullParameter(r7, "ranking");
        Intrinsics.checkNotNullParameter(r8, "token");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
    }

    @Nullable
    public final ActivityBean a() {
        return this.d;
    }

    public final long b() {
        return this.a;
    }

    @NotNull
    public final List<com.yy.hiyo.bbs.bussiness.videolist.g.a> c() {
        return this.e;
    }

    @Nullable
    public final List<Integer> d() {
        return this.h;
    }

    @NotNull
    public final TagBean e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j0) == true) goto L8;
        return false;
    L8:
        j0 r9 = (j0) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    public int hashCode() {
        int r0 = ((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        ActivityBean r1 = this.d;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((((r0 + r3) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31;
        List<String> r5 = this.g;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        List<Integer> r8 = this.h;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return r7 + r2;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public String toString() {
        return "TagPageData(joinedCounts=" + this.a + ", avatarList=" + this.b + ", tagBean=" + this.c + ", activity=" + this.d + ", ranking=" + this.e + ", token=" + this.f + ", contributorList=" + this.g + ", tabTypeList=" + this.h + ')';
    }
}
