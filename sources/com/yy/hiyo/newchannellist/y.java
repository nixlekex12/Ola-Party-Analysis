package com.yy.hiyo.newchannellist;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class y<T> {

    @NotNull
    private final List<T> a;
    private final long b;
    private final boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    public y(@NotNull List<? extends T> r2, long r3, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ y b(y r0, List r1, long r2, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.a;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.b;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r4 = r0.c;
    L12:
        return r0.a(r1, r2, r4);
    }

    @NotNull
    public final y<T> a(@NotNull List<? extends T> r2, long r3, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        return new y(r2, r3, r5);
    }

    @NotNull
    public final List<T> c() {
        return this.a;
    }

    public final boolean d() {
        return this.c;
    }

    public final long e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof y) == true) goto L8;
        return false;
    L8:
        y r9 = (y) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int r0 = ((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
        boolean r1 = this.c;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "PageData(data.size=" + this.a.size() + ", offset=" + this.b + ", hasMore=" + this.c + ')';
    }
}
