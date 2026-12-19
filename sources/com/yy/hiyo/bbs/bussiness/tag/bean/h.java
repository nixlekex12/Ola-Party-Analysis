package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements e0 {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long f;

    @NotNull
    private final String g;

    @NotNull
    private final String h;

    public h(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, long r7, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r4, "userAvatar");
        Intrinsics.checkNotNullParameter(r5, "userName");
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r9, "liveCover");
        Intrinsics.checkNotNullParameter(r10, "liveStream");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r9;
        this.h = r10;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.h;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.a;
    }

    @NotNull
    public final String f() {
        return this.c;
    }
}
