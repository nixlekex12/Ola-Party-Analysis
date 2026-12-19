package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    @NotNull
    private final String a;
    private final long b;
    private final int c;

    @NotNull
    private final String d;

    public v() {
        this(null, 0, 0, null, 15, null);
    }

    public v(@NotNull String r2, long r3, int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
        Intrinsics.checkNotNullParameter(r6, "jumpLink");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
    }

    public /* synthetic */ v(String r5, long r6, int r8, String r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L5;
        String r12 = "";
    L7:
        if ((r10 & 2) == 0) goto L9;
        r6 = 0;
    L9:
        long r1 = r6;
        if ((r10 & 4) == 0) goto L12;
        int r3 = 0;
    L14:
        if ((r10 & 8) == 0) goto L16;
        String r13 = "";
    L17:
        this(r12, r1, r3, r13);
        return;
    L16:
        r13 = r9;
        goto L17
    L12:
        r3 = r8;
        goto L14
    L5:
        r12 = r5;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    public final long c() {
        return this.b;
    }

    public final int d() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof v) == true) goto L8;
        return false;
    L8:
        v r9 = (v) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameEntity(gameId=" + this.a + ", otherUid=" + this.b + ", type=" + this.c + ", jumpLink=" + this.d + ')';
    }
}
