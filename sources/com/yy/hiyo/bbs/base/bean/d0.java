package com.yy.hiyo.bbs.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.proto.r.d b;

    @NotNull
    private final List<c0> c;

    public d0(@NotNull String r2, @NotNull com.yy.hiyo.proto.r.d r3, @NotNull List<c0> r4) {
        Intrinsics.checkNotNullParameter(r2, "postId");
        Intrinsics.checkNotNullParameter(r3, "page");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<c0> a() {
        return this.c;
    }

    @NotNull
    public final com.yy.hiyo.proto.r.d b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof d0) == true) goto L8;
        return false;
    L8:
        d0 r6 = (d0) r5;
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
        return "LikedUsersPageData(postId=" + this.a + ", page=" + this.b + ", data=" + this.c + ')';
    }
}
