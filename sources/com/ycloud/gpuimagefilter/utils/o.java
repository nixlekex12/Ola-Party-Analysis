package com.ycloud.gpuimagefilter.utils;

import com.ycloud.gpuimagefilter.utils.k;

/* JADX INFO: loaded from: classes4.dex */
public class o<K, V extends k<V>> extends l<K, V> {
    public o() {
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [V, java.lang.Object] */
    public l.b o(K r4, com.ycloud.gpuimagefilter.param.c r5, K r6) {
        monitor-enter(this);
        l.b r0 = new l.b();     // Catch: Throwable -> L12
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L12
        r0.b = false;     // Catch: Throwable -> L12
        V r7 = n(r4, r6);     // Catch: Throwable -> L12
        r0.f = r7;     // Catch: Throwable -> L12
        if (r7 == null) goto L9;
        r7.d(r5);     // Catch: Throwable -> L12
        if (((k) r0.f).isDupable() == false) goto L8;
        r0.f = ((k) r0.f).duplicate();     // Catch: Throwable -> L12
    L8:
        r0.b = true;     // Catch: Throwable -> L12
    L9:
        com.ycloud.toolbox.log.c.j(this, "datastore.addFilterParameter, version=" + r0.a);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    public l.b p() {
        monitor-enter(this);
        l.b r0 = new l.b();     // Catch: Throwable -> L6
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L6
        r0.b = false;     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference failed for: r4v13, types: [V, java.lang.Object] */
    public l.b q(K r4, int r5, com.ycloud.gpuimagefilter.param.c r6, K r7, boolean r8) {
        monitor-enter(this);
        l.b r0 = new l.b();     // Catch: Throwable -> L15
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L15
        r0.b = false;     // Catch: Throwable -> L15
        V r9 = n(r4, r7);     // Catch: Throwable -> L15
        r0.f = r9;     // Catch: Throwable -> L15
        if (r9 == null) goto L13;
        r9.g(r5, r6);     // Catch: Throwable -> L15
        if (r8 == true) goto L8;
    L11:
        String r10 = "datastore.modifyFilterParameter, version=" + r0.a;     // Catch: Throwable -> L15
    L10:
        com.ycloud.toolbox.log.c.b(this, r10);     // Catch: Throwable -> L15
        r0.b = true;     // Catch: Throwable -> L15
        goto L13
    L8:
        if (((k) r0.f).isDupable() == false) goto L11;
        r0.f = ((k) r0.f).duplicate();     // Catch: Throwable -> L15
        r10 = "datastore.modifyFilterParameter, version=" + r0.a;     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return r0;
    L15:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Type inference failed for: r4v12, types: [V, java.lang.Object] */
    public l.b r(K r4, com.ycloud.gpuimagefilter.param.c r5, K r6) {
        monitor-enter(this);
        l.b r0 = new l.b();     // Catch: Throwable -> L12
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L12
        r0.b = false;     // Catch: Throwable -> L12
        V r7 = n(r4, r6);     // Catch: Throwable -> L12
        r0.f = r7;     // Catch: Throwable -> L12
        if (r7 == null) goto L9;
        r7.m(r5);     // Catch: Throwable -> L12
        if (((k) r0.f).isDupable() == false) goto L8;
        r0.f = ((k) r0.f).duplicate();     // Catch: Throwable -> L12
    L8:
        r0.b = true;     // Catch: Throwable -> L12
    L9:
        com.ycloud.toolbox.log.c.j(this, "datastore.resetFilterParameter, version=" + r0.a);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r0;
    L12:
        th = move-exception;
        throw th;
    }

    public l.b s(K r4, int r5, com.ycloud.gpuimagefilter.param.c r6, K r7) {
        monitor-enter(this);
        l.b r0 = new l.b();     // Catch: Throwable -> L8
        r0.a = this.a.incrementAndGet();     // Catch: Throwable -> L8
        r0.b = false;     // Catch: Throwable -> L8
        V r8 = n(r4, r7);     // Catch: Throwable -> L8
        r0.f = r8;     // Catch: Throwable -> L8
        if (r8 == null) goto L6;
        r8.h(r5, r6);     // Catch: Throwable -> L8
        r0.b = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }
}
