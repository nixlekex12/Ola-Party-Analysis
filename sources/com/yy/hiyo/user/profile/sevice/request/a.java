package com.yy.hiyo.user.profile.sevice.request;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    private final long a;

    @NotNull
    private final RequestType b;

    @NotNull
    private RequestStatus c;
    private long d;
    private long e;
    private boolean f;
    private final long g;

    public a(long r2, @NotNull RequestType r4) {
        Intrinsics.checkNotNullParameter(r4, "requestType");
        this.a = r2;
        this.b = r4;
        this.c = RequestStatus.NONE;
        this.g = 5000;
    }

    public final long a() {
        return this.d;
    }

    public final long b() {
        return this.e;
    }

    @NotNull
    public final RequestType c() {
        return this.b;
    }

    @NotNull
    public final RequestStatus d() {
        return this.c;
    }

    public long e() {
        return this.g;
    }

    public final long f() {
        return this.a;
    }

    public final boolean g() {
        return this.f;
    }

    public abstract void h();

    public final void i(boolean r1) {
        this.f = r1;
    }

    public final void j(long r1) {
        this.d = r1;
    }

    public final void k(long r1) {
        this.e = r1;
    }

    public final void l(@NotNull RequestStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }
}
