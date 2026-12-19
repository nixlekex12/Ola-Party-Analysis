package com.yy.hiyo.channel.plugins.radio.service;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final boolean a;

    public a(boolean r1) {
        this.a = r1;
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (this.a == ((a) r4).a) goto L11;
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
        return "CreateFansClubConfig(isAllowToCreate=" + this.a + ')';
    }
}
