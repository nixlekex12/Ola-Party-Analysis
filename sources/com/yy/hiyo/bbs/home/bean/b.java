package com.yy.hiyo.bbs.home.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private final e a;

    @NotNull
    private final com.yy.appbase.recommend.bean.d b;

    @NotNull
    private final String c;
    private final int d;

    public b(@NotNull e r2, @NotNull com.yy.appbase.recommend.bean.d r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "followUserInfo");
        Intrinsics.checkNotNullParameter(r3, "channelBase");
        Intrinsics.checkNotNullParameter(r4, "gameName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final com.yy.appbase.recommend.bean.d a() {
        return this.b;
    }

    @NotNull
    public final e b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d;
    }

    @NotNull
    public String toString() {
        return "FollowNoticeBean(followUserInfo=" + this.a + ", channelBase=" + this.b + ", gameName=" + this.c + ", followType=" + this.d + ')';
    }
}
