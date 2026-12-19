package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    private final List<com.yy.appbase.recommend.bean.p> a;

    @Nullable
    private final f1 b;

    public a(@NotNull List<com.yy.appbase.recommend.bean.p> r2, @Nullable f1 r3) {
        Intrinsics.checkNotNullParameter(r2, "tabs");
        this.a = r2;
        this.b = r3;
    }

    @Nullable
    public final f1 a() {
        return this.b;
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.p> b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        f1 r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "AllTabData(tabs=" + this.a + ", defaultTabBaseData=" + this.b + ')';
    }
}
