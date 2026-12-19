package com.yy.hiyo.im.session.base.data;

import biz.UserInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    @NotNull
    private final UserInfo a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long e;

    @NotNull
    private final String f;

    public e(@NotNull UserInfo r2, int r3, @NotNull String r4, @NotNull String r5, long r6, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r2, "userInfoKS");
        Intrinsics.checkNotNullParameter(r4, "gid");
        Intrinsics.checkNotNullParameter(r5, "roomId");
        Intrinsics.checkNotNullParameter(r8, "lastPlayGid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    public final long b() {
        return this.e;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    @NotNull
    public final UserInfo e() {
        return this.a;
    }
}
