package com.duowan.hiyo.virtualscene.core;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private String c;

    @Nullable
    private com.duowan.hiyo.virtualscene.base.bean.b d;

    @NotNull
    private String e;

    public b(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "sceneId");
        Intrinsics.checkNotNullParameter(r3, "gid");
        this.a = r2;
        this.b = r3;
        this.c = "";
        this.e = "";
    }

    @NotNull
    public final String a() {
        return this.e;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @Nullable
    public final com.duowan.hiyo.virtualscene.base.bean.b e() {
        return this.d;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void h(@Nullable com.duowan.hiyo.virtualscene.base.bean.b r1) {
        this.d = r1;
    }
}
