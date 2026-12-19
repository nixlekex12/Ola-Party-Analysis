package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.util.m;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {
    private final k a;
    private final File b;
    private final long c;
    private final c d;
    private com.bumptech.glide.disklrucache.b e;

    @Deprecated
    protected e(File r2, long r3) {
        this.d = new c();
        this.b = r2;
        this.c = r3;
        this.a = new k();
    }

    public static a c(File r1, long r2) {
        return new e(r1, r2);
    }

    private synchronized com.bumptech.glide.disklrucache.b d() throws IOException {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.e != null) goto L6;
        this.e = com.bumptech.glide.disklrucache.b.C(this.b, 1, 1, this.c);     // Catch: Throwable -> L9
    L6:
        com.bumptech.glide.disklrucache.b r0 = this.e;     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }

    private synchronized void e() {
        monitor-enter(this);
        this.e = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public void a(com.bumptech.glide.load.c r4, a.b r5) {
        String r6 = this.a.b(r4);
        this.d.a(r6);
        m.u("DiskLruCacheWrapper", 2);     // Catch: Throwable -> L27
        com.bumptech.glide.disklrucache.b r1 = d();     // Catch: IOException -> L20 Throwable -> L27
        if (r1.w(r6) == null) goto L8;
        this.d.b(r6);
        return;
    L8:
        com.bumptech.glide.disklrucache.b.c r2 = r1.s(r6);     // Catch: IOException -> L20 Throwable -> L27
        if (r2 == null) goto L19;
    L15:
        th = move-exception;
        r2.b();     // Catch: IOException -> L20 Throwable -> L27
        throw th;     // Catch: IOException -> L20 Throwable -> L27
    L12:
        if (r5.a(r2.f(0)) == false) goto L14;
        r2.e();     // Catch: Throwable -> L15
    L14:
        r2.b();     // Catch: IOException -> L20 Throwable -> L27
    L25:
        this.d.b(r6);
        return;
    L19:
        throw new IllegalStateException("Had two simultaneous puts for: " + r6);     // Catch: IOException -> L20 Throwable -> L27
    L20:
        e = move-exception;
        if (m.u("DiskLruCacheWrapper", 5) == false) goto L25;
        Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        this.d.b(r6);
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public File b(com.bumptech.glide.load.c r4) {
        String r5 = this.a.b(r4);
        m.u("DiskLruCacheWrapper", 2);
        com.bumptech.glide.disklrucache.b.e r6 = d().w(r5);     // Catch: IOException -> L7
        if (r6 == null) goto L14;
        return r6.a(0);
    L14:
        return null;
    L7:
        e = move-exception;
        if (m.u("DiskLruCacheWrapper", 5) == false) goto L16;
        Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
        return null;
    L16:
        return null;
    }

    @Override // com.bumptech.glide.load.engine.cache.a
    public synchronized void clear() {
        monitor-enter(this);
        d().n();     // Catch: Throwable -> L6 IOException -> L8
    L4:
        e();     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        if (m.u("DiskLruCacheWrapper", 5) == false) goto L4;
        Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        e();     // Catch: Throwable -> L17
        throw th;     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }
}
