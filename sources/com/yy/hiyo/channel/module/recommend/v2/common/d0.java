package com.yy.hiyo.channel.module.recommend.v2.common;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends a {

    @NotNull
    private final String a;
    private boolean b;

    public d0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final void c(boolean r1) {
        this.b = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof d0) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((d0) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnNationSelect " + this.a;
    }
}
