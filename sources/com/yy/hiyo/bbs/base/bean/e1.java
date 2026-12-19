package com.yy.hiyo.bbs.base.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 {

    @SerializedName("id")
    @NotNull
    private final String a;

    @SerializedName("recentlyVisit")
    private long b;

    @SerializedName("firstVisit")
    private long c;

    public e1(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.a = r2;
    }

    public final long a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public final void d(long r1) {
        this.c = r1;
    }

    public final void e(long r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof e1) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((e1) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "VisitLogItem(id=" + this.a + ')';
    }
}
