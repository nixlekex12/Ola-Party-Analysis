package com.yy.appbase.recommend.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    private final String a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private long d;
    private long e;

    public b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "id");
        this.a = r2;
        this.b = "";
        this.c = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final void d(long r1) {
        this.d = r1;
    }

    public final void e(long r1) {
        this.e = r1;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }

    @NotNull
    public String toString() {
        return "BannerItem(id=" + this.a + ", pic='" + this.b + "', jumpUrl='" + this.c + "')";
    }
}
