package com.yy.hiyo.channel.module.recommend.v2.common;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j0 extends a {
    private final boolean a;

    public j0(boolean r2) {
        super(null);
        this.a = r2;
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof j0) == true) goto L9;
        return false;
    L9:
        if (this.a == ((j0) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        boolean r0 = this.a;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "OnRankingClick(showContribution=" + this.a + ')';
    }
}
