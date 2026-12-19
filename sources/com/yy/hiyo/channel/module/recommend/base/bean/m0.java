package com.yy.hiyo.channel.module.recommend.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class m0<T> {

    @NotNull
    private final List<T> a;

    @NotNull
    private final p0 b;

    public m0(@NotNull List<T> r2, @NotNull p0 r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "page");
        this.a = r2;
        this.b = r3;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof m0) == true) goto L8;
        return false;
    L8:
        m0 r6 = (m0) r5;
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
        return "NewPageData(data=" + this.a + ", page=" + this.b + ')';
    }
}
