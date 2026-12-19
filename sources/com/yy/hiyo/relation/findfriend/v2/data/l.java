package com.yy.hiyo.relation.findfriend.v2.data;

import com.yy.hiyo.bbs.base.bean.e0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class l implements e0 {

    @NotNull
    private final List<com.yy.hiyo.share.base.a> a;
    private final boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public l(@NotNull List<? extends com.yy.hiyo.share.base.a> r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "channelList");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<com.yy.hiyo.share.base.a> a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "ShareChannelItemData(channelList=" + this.a + ", isHasFriends=" + this.b + ')';
    }
}
