package com.yy.hiyo.record.common.mtv.musiclib.search;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    @NotNull
    private com.yy.hiyo.record.common.mtv.musiclib.data.a a;

    @NotNull
    private com.yy.hiyo.record.common.mtv.musiclib.a b;
    private long c;

    public j(@NotNull com.yy.hiyo.record.common.mtv.musiclib.data.a r2, @NotNull com.yy.hiyo.record.common.mtv.musiclib.a r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "searchDataHander");
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final com.yy.hiyo.record.common.mtv.musiclib.a a() {
        return this.b;
    }

    @NotNull
    public final com.yy.hiyo.record.common.mtv.musiclib.data.a b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j) == true) goto L8;
        return false;
    L8:
        j r9 = (j) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    @NotNull
    public String toString() {
        return "SearchHandlerData(searchDataHander=" + this.a + ", callback=" + this.b + ", type=" + this.c + ')';
    }
}
