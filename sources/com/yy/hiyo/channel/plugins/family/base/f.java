package com.yy.hiyo.channel.plugins.family.base;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String a;

    @NotNull
    private final List<c> b;

    public f(@NotNull String r2, @NotNull List<c> r3) {
        Intrinsics.checkNotNullParameter(r2, "jumpUrl");
        Intrinsics.checkNotNullParameter(r3, "families");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<c> a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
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
        return "FamilyRank(jumpUrl=" + this.a + ", families=" + this.b + ')';
    }
}
