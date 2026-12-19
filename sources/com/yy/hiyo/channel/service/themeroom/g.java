package com.yy.hiyo.channel.service.themeroom;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final int a;
    private final int b;
    private final long c;

    public g(int r1, int r2, long r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof g) == true) goto L8;
        return false;
    L8:
        g r9 = (g) r8;
        if (this.a == r9.a) goto L12;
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
        return (((this.a * 31) + this.b) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    @NotNull
    public String toString() {
        return "OpenActPanelNotify(themeId=" + this.a + ", from=" + this.b + ", timestamp=" + this.c + ')';
    }
}
