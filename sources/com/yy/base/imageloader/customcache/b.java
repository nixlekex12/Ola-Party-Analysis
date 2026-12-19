package com.yy.base.imageloader.customcache;

import com.bumptech.glide.load.engine.bitmap_recycle.i;

/* JADX INFO: loaded from: classes5.dex */
public class b extends i {
    public b(int r1) {
        super(r1);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.i, com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized void c(int r1) {
        monitor-enter(this);
        super.c(r1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.i, com.bumptech.glide.load.engine.bitmap_recycle.b
    public synchronized <T> T d(int r1, Class<T> r2) {
        monitor-enter(this);
        T r3 = (T) super.d(r1, r2);
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }
}
