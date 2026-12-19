package com.joyy.hagorpc.impl;

import com.joyy.hagorpc.RPCCallException;
import com.joyy.hagorpc.internal.RPCRequest;
import com.joyy.hagorpc.internal.n;
import com.joyy.hagorpc.internal.p0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.k;
import kotlin.ranges.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c implements n {

    @NotNull
    private static final a g = null;
    private final long a;
    private final int b;

    @NotNull
    private kotlinx.atomicfu.c c;

    @NotNull
    private kotlinx.atomicfu.d d;

    @NotNull
    private final String e;

    @NotNull
    private final kotlinx.atomicfu.c f;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        g = new a(null);
    }

    public c(long r3) {
        this.a = r3;
        this.b = 429;
        this.c = kotlinx.atomicfu.b.c(0);
        this.d = kotlinx.atomicfu.b.e(0);
        this.e = "BackOffStrategy";
        this.f = kotlinx.atomicfu.b.c(0);
    }

    public static /* synthetic */ void a(c r0) {
        g(r0);
    }

    private final void e(RPCRequest r9) {
        RPCRequest.v(r9, false, false, this.b, "request is rejected because of 429", null, 16, null);
    }

    private final void f(RPCRequest r7) {
        if (this.f.e() != 2) goto L5;
        return;
    L5:
        if (this.f.e() != 0) goto L7;
        this.d.d(com.hago.kmmbase.c.a.a());
    L7:
        this.f.g(2);
        this.c.f();
        long r0 = h();
        new p0("TryLeaveBlock", new b(this)).a(r0);
        com.joyy.hagorpc.birdge.b.a.b(this.e, "enterBlockStatus;isFromHttp:" + r7.l() + ";status:" + this.f.e() + ";blockTime:" + r0);
    }

    private static final void g(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.j();
    }

    private final long h() {
        long r0 = this.a;
        int r2 = this.c.e();
        return l.g((((long) (r2 * r2)) * r0) + l.m(new k(50, r0), Random.Default), 60000);
    }

    private final void i() {
        if (this.f.e() == 0) goto L6;
        this.f.g(0);
        this.c.g(0);
        this.d.d(0);
        com.joyy.hagorpc.birdge.b.a.b(this.e, "leaveBlockStatus");
        return;
    }

    private final void j() {
        this.f.a(2, 1);
        com.joyy.hagorpc.birdge.b.a.b(this.e, "tryLeaveBlockStatus");
    }

    @Override // com.joyy.hagorpc.internal.u0
    public void b(@NotNull RPCRequest r5) {
        Intrinsics.checkNotNullParameter(r5, "wsRequest");
        long r0 = this.d.b();
        if (r0 > 0) goto L5;
        return;
    L5:
        if (com.hago.kmmbase.c.a.a() <= r0) goto L9;
        i();
        return;
    }

    @Override // com.joyy.hagorpc.internal.u0
    public void c(@NotNull RPCRequest r3, @NotNull RPCCallException r4) {
        Intrinsics.checkNotNullParameter(r3, "wsRequest");
        Intrinsics.checkNotNullParameter(r4, "ex");
        if (r4.getCode() != this.b) goto L6;
        r4.disableCanRetry$HagoRpc_release();
        f(r3);
        return;
    }

    @Override // com.joyy.hagorpc.internal.n
    public boolean d(@NotNull RPCRequest r3) {
        Intrinsics.checkNotNullParameter(r3, "wsRequest");
        if (this.f.e() != 2) goto L5;
        e(r3);
        return true;
    L5:
        return false;
    }
}
