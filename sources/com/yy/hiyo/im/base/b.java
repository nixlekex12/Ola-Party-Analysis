package com.yy.hiyo.im.base;

import com.google.gson.annotations.SerializedName;
import com.yy.hiyo.channel.base.service.v0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @SerializedName(alternate = {"limit"}, value = "num")
    private final long a;
    private long b;
    private long c;
    private long d;
    private boolean e;

    @Nullable
    private v0.h f;
    private boolean g;

    public b(long r1, long r3, long r5) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.e = true;
    }

    @Nullable
    public final v0.h a() {
        return this.f;
    }

    public final boolean b() {
        return this.g;
    }

    public final long c() {
        return this.a;
    }

    public final void d(boolean r1) {
        this.e = r1;
    }

    public final void e(@Nullable v0.h r1) {
        this.f = r1;
    }

    public final void f(boolean r1) {
        this.g = r1;
    }

    public final void g(long r1) {
        this.d = r1;
    }
}
