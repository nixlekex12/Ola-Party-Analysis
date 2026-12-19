package com.yy.base.imageloader.customcache;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.j;
import com.yy.base.imageloader.g;
import com.yy.base.logger.m;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public class c extends j {
    private static boolean n;
    private HashMap<Bitmap, Integer> l;
    private int m;

    static {
        if (g.a == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        n = r0;
        return;
    L5:
        if (com.yy.base.g.f == false) goto L7;
        r0 = true;
        goto L8
    }

    public c(int r3) {
        super(r3);
        this.l = new HashMap();
        this.m = -1;
    }

    private void s() {
        HashMap<Bitmap, Integer> r0 = this.l;
        monitor-enter(r0);
        this.l.clear();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void t(Bitmap r3) {
        HashMap<Bitmap, Integer> r0 = this.l;
        monitor-enter(r0);
        this.l.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j, com.bumptech.glide.load.engine.bitmap_recycle.d
    public void a() {
        super.a();
        s();
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j, com.bumptech.glide.load.engine.bitmap_recycle.d
    public synchronized void b(Bitmap r6) {
        monitor-enter(this);
        if (r6 != null) goto L24;
    L13:
        if (r6 != null) goto L15;
    L17:
        if (r6 == null) goto L22;
        super.b(r6);     // Catch: Throwable -> L11
    L22:
        monitor-exit(this);
        return;
    L15:
        if (n == false) goto L17;
        m.o();     // Catch: Throwable -> L11
        goto L17
    L24:
    L11:
        th = move-exception;
        throw th;
    L5:
        if (r6.getByteCount() <= 1572864.0d) goto L13;
        if (n == false) goto L9;
        m.o();     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j, com.bumptech.glide.load.engine.bitmap_recycle.d
    public void c(int r4) {
        m.l("YYLruBitmapPool", "trimMemory, level=" + r4, new Object[0]);
        if (r4 < 40) goto L5;
        super.c(r4);
        return;
    L5:
        super.c(40);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j, com.bumptech.glide.load.engine.bitmap_recycle.d
    @TargetApi(12)
    public synchronized Bitmap e(int r1, int r2, Bitmap.Config r3) {
        monitor-enter(this);
        if (r1 <= 0) goto L17;
        if (r2 <= 0) goto L17;
        Bitmap r4 = super.e(r1, r2, r3);     // Catch: Throwable -> L13
        if (r4 != null) goto L9;
    L11:
        monitor-exit(this);
        return r4;
    L9:
        if (n == false) goto L11;
        m.o();     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L17:
        monitor-exit(this);
        return null;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.j
    protected void q(Bitmap r1) {
        super.q(r1);
        t(r1);
    }
}
