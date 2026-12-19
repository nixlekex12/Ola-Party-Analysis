package com.applovin.impl;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
final class h1 extends MediaCodec.Callback {
    private final Object a;
    private final HandlerThread b;
    private Handler c;
    private final kb d;
    private final kb e;
    private final ArrayDeque f;
    private final ArrayDeque g;
    private MediaFormat h;
    private MediaFormat i;
    private MediaCodec.CodecException j;
    private long k;
    private boolean l;
    private IllegalStateException m;

    h1(HandlerThread r2) {
        this.a = new Object();
        this.b = r2;
        this.d = new kb();
        this.e = new kb();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
    }

    private void a(MediaFormat r3) {
        this.e.a(-2);
        this.g.add(r3);
    }

    public static /* synthetic */ void a(h1 r0, Runnable r1) {
        r0.b(r1);
    }

    private void a(IllegalStateException r2) {
        Object r0 = this.a;
        monitor-enter(r0);
        this.m = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void b() {
        if (this.g.isEmpty() == true) goto L5;
        this.i = (MediaFormat) this.g.getLast();
    L5:
        this.d.a();
        this.e.a();
        this.f.clear();
        this.g.clear();
        this.j = null;
    }

    private /* synthetic */ void b(Runnable r1) {
        c(r1);
    }

    private void c(Runnable r2) {
        Object r0 = this.a;
        monitor-enter(r0);
        d(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void d(Runnable r6) {
        if (this.l == false) goto L5;
        return;
    L5:
        long r0 = this.k - 1;
        this.k = r0;
        if (r0 <= 0) goto L8;
        return;
    L8:
        if (r0 >= 0) goto L11;
        a(new IllegalStateException());
        return;
    L11:
        b();
        r6.run();     // Catch: Exception -> L14 IllegalStateException -> L16
    L22:
        return;
    L16:
        e = move-exception;
        a(e);
        return;
    L14:
        e = move-exception;
        a(new IllegalStateException(e));
    }

    private boolean d() {
        if (this.k <= 0) goto L5;
    L8:
        return true;
    L5:
        if (this.l == true) goto L8;
        return false;
    }

    private void e() {
        f();
        g();
    }

    private void f() {
        IllegalStateException r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        this.m = null;
        throw r0;
    }

    private void g() {
        MediaCodec.CodecException r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        this.j = null;
        throw r0;
    }

    public int a() {
        Object r0 = this.a;
        monitor-enter(r0);
        int r2 = -1;
        if (d() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return -1;
    L8:
        e();     // Catch: Throwable -> L14
        if (this.d.c() == true) goto L12;
        r2 = this.d.d();     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r2;
    L14:
        th = move-exception;
        throw th;
    }

    public int a(MediaCodec.BufferInfo r10) {
        Object r0 = this.a;
        monitor-enter(r0);
    L20:
        th = move-exception;
        throw th;
    L5:
        if (d() == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return -1;
    L8:
        e();     // Catch: Throwable -> L20
        if (this.e.c() == false) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return -1;
    L12:
        int r1 = this.e.d();     // Catch: Throwable -> L20
        if (r1 < 0) goto L16;
        a1.b(this.h);     // Catch: Throwable -> L20
        MediaCodec.BufferInfo r2 = (MediaCodec.BufferInfo) this.f.remove();     // Catch: Throwable -> L20
        r10.set(r2.offset, r2.size, r2.presentationTimeUs, r2.flags);     // Catch: Throwable -> L20
    L18:
        monitor-exit(r0);     // Catch: Throwable -> L20
        return r1;
    L16:
        if (r1 != (-2)) goto L18;
        this.h = (MediaFormat) this.g.remove();     // Catch: Throwable -> L20
        goto L18
    }

    public void a(MediaCodec r3) {
        if (this.c != null) goto L5;
        boolean r0 = true;
    L6:
        a1.b(r0);
        com.yy.base.taskexecutor.hook.f.h(this.b, "\u200bcom.applovin.impl.h1").start();
        Handler r1 = new Handler(this.b.getLooper());
        yx.a(r3, this, r1);
        this.c = r1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public void a(final Runnable r6) {
        Object r0 = this.a;
        monitor-enter(r0);
        this.k++;     // Catch: Throwable -> L7
        ((Handler) yp.a(this.c)).post(new zx(this, r6));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public MediaFormat c() {
        Object r0 = this.a;
        monitor-enter(r0);
        MediaFormat r1 = this.h;     // Catch: Throwable -> L10
        if (r1 == null) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L9:
        throw new IllegalStateException();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public void h() {
        Object r0 = this.a;
        monitor-enter(r0);
        this.l = true;     // Catch: Throwable -> L8
        this.b.quit();     // Catch: Throwable -> L8
        b();     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public void onError(MediaCodec r1, MediaCodec.CodecException r2) {
        Object r3 = this.a;
        monitor-enter(r3);
        this.j = r2;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public void onInputBufferAvailable(MediaCodec r2, int r3) {
        Object r4 = this.a;
        monitor-enter(r4);
        this.d.a(r3);     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputBufferAvailable(MediaCodec r2, int r3, MediaCodec.BufferInfo r4) {
        Object r5 = this.a;
        monitor-enter(r5);
        MediaFormat r0 = this.i;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        a(r0);     // Catch: Throwable -> L10
        this.i = null;     // Catch: Throwable -> L10
    L7:
        this.e.a(r3);     // Catch: Throwable -> L10
        this.f.add(r4);     // Catch: Throwable -> L10
        monitor-exit(r5);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // android.media.MediaCodec.Callback
    public void onOutputFormatChanged(MediaCodec r1, MediaFormat r2) {
        Object r3 = this.a;
        monitor-enter(r3);
        a(r2);     // Catch: Throwable -> L7
        this.i = null;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
