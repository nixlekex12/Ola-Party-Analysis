package com.yy.hiyo.channel.service.themeroom;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final String a;
    private final int b;
    private final long c;

    public c(@NotNull String r2, int r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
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

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    @NotNull
    public String toString() {
        return "CloseThemeActNotify(cid=" + this.a + ", themeId=" + this.b + ", timestamp=" + this.c + ')';
    }
}
