package com.yy.hiyo.channel.plugins.multivideo;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends com.yy.hiyo.channel.cbase.module.ktv.base.k {
    private final boolean e;

    public y(boolean r3) {
        super(true, true, false, true);
        this.e = r3;
    }

    public final boolean e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof y) == true) goto L9;
        return false;
    L9:
        if (this.e == ((y) r4).e) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        boolean r0 = this.e;
        if (r0 == false) goto L6;
        return 1;
    L6:
        return r0 ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "MultivideoKtvConfigBean(enableMultivideoKtv=" + this.e + ')';
    }
}
