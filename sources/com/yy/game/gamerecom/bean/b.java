package com.yy.game.gamerecom.bean;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends a {

    @NotNull
    private final String a;
    private final long b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;
    private final long f;
    private final int g;

    @Nullable
    private final GameInfo h;
    private final boolean i;
    private final boolean j;

    public b(@NotNull String r2, long r3, @NotNull String r5, @NotNull String r6, @NotNull String r7, long r8, int r10, @Nullable GameInfo r11, boolean r12, boolean r13) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r5, "ownerName");
        Intrinsics.checkNotNullParameter(r6, "cname");
        Intrinsics.checkNotNullParameter(r7, "ownerAvatar");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r10;
        this.h = r11;
        this.i = r12;
        this.j = r13;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @Nullable
    public final GameInfo c() {
        return this.h;
    }

    public final int d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public final long f() {
        return this.f;
    }

    public final boolean g() {
        return this.j;
    }
}
