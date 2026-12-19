package com.yy.hiyo.im.session.oas.data.msg;

import com.google.gson.annotations.Expose;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    @Expose(deserialize = false, serialize = false)
    @NotNull
    private String a;

    @Expose(deserialize = false, serialize = false)
    private int b;

    @Expose(deserialize = false, serialize = false)
    @NotNull
    private String c;

    @Expose(deserialize = false, serialize = false)
    private long d;

    @Expose(deserialize = false, serialize = false)
    private boolean e;

    @Expose(deserialize = false, serialize = false)
    @NotNull
    private String f;

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private Object g;

    public a() {
        this.a = "";
        this.c = "";
        this.f = "";
    }

    @Nullable
    public final Object a() {
        return this.g;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    public final int e() {
        return this.b;
    }

    public final boolean f() {
        return this.e;
    }

    public final long g() {
        return this.d;
    }

    public final void h(@Nullable Object r1) {
        this.g = r1;
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void k(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void l(int r1) {
        this.b = r1;
    }

    public final void m(boolean r1) {
        this.e = r1;
    }

    public final void n(long r1) {
        this.d = r1;
    }
}
