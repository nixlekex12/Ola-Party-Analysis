package com.yy.hiyo.linkmic.data.entity;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {
    private final long a;

    public c(long r1) {
        this.a = r1;
    }

    public final long a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L9;
        return false;
    L9:
        if (this.a == ((c) r8).a) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return androidx.privacysandbox.ads.adservices.adselection.b.a(this.a);
    }

    @NotNull
    public String toString() {
        return "CloseJoinMic(operationUid=" + this.a + ')';
    }
}
