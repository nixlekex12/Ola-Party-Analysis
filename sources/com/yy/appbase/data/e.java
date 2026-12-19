package com.yy.appbase.data;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e {

    @NotNull
    private final String a;
    private final long b;
    private final int c;

    public e(@NotNull String r2, long r3, int r5) {
        Intrinsics.checkNotNullParameter(r2, "nick");
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final long c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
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
        return (((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "InviteFriendData(nick=" + this.a + ", uid=" + this.b + ", inviteType=" + this.c + ')';
    }
}
