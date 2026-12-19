package com.yy.hiyo.channel.base.bean;

import com.yy.hiyo.channel.base.OnlineUserInviteStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 {
    private final long a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private OnlineUserInviteStatus e;

    public z0(long r2, long r4, @NotNull String r6, @NotNull String r7, @NotNull OnlineUserInviteStatus r8) {
        Intrinsics.checkNotNullParameter(r6, "nick");
        Intrinsics.checkNotNullParameter(r7, "avatar");
        Intrinsics.checkNotNullParameter(r8, "inviteStatus");
        this.a = r2;
        this.b = r4;
        this.c = r6;
        this.d = r7;
        this.e = r8;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final OnlineUserInviteStatus b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public final long d() {
        return this.a;
    }

    public final long e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof z0) == true) goto L8;
        return false;
    L8:
        z0 r9 = (z0) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(@NotNull OnlineUserInviteStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnlineUserSearchInfo(uid=" + this.a + ", vid=" + this.b + ", nick=" + this.c + ", avatar=" + this.d + ", inviteStatus=" + this.e + ')';
    }
}
