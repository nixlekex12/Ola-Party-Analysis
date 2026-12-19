package com.opensource.svgaplayer.recycle;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class i implements d {
    private static final Bitmap.Config k = null;
    private final j a;
    private final Set<Bitmap.Config> b;
    private final long c;
    private final a d;
    private long e;
    private long f;
    private int g;
    private int h;
    private int i;
    private int j;

    private interface a {
        void a(Bitmap r1);

        void b(Bitmap r1);
    }

    private static final class b implements a {
        b() {
        }

        @Override // com.opensource.svgaplayer.recycle.i.a
        public void a(Bitmap r1) {
        }

        @Override // com.opensource.svgaplayer.recycle.i.a
        public void b(Bitmap r1) {
        }
    }

    static {
        k = Bitmap.Config.ARGB_8888;
    }

    public i(long r3) {
        this(r3, k(), j());
    }

    i(long r1, j r3, Set<Bitmap.Config> r4) {
        this.c = r1;
        this.e = r1;
        this.a = r3;
        this.b = r4;
        this.d = new b();
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void d(Bitmap.Config r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        return;
    L6:
        if (r3 == Bitmap.Config.HARDWARE) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + r3 + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    @NonNull
    private static Bitmap f(int r0, int r1, @Nullable Bitmap.Config r2) {
        if (r2 != null) goto L6;
        r2 = k;
    L6:
        return Bitmap.createBitmap(r0, r1, r2);
    }

    private void g() {
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L6;
        h();
        return;
    }

    private void h() {
        com.opensource.svgaplayer.utils.log.d.f("LruBitmapPool", "Hits=" + this.g + ", misses=" + this.h + ", puts=" + this.i + ", evictions=" + this.j + ", currentSize=" + this.f + ", maxSize=" + this.e + "\nStrategy=" + this.a);
    }

    private void i() {
        p(this.e);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static Set<Bitmap.Config> j() {
        HashSet r0 = new HashSet(Arrays.asList(Bitmap.Config.values()));
        r0.add(null);
        if (Build.VERSION.SDK_INT < 26) goto L6;
        r0.remove(Bitmap.Config.HARDWARE);
    L6:
        return Collections.unmodifiableSet(r0);
    }

    private static j k() {
        return new l();
    }

    @Nullable
    private synchronized Bitmap l(int r6, int r7, @Nullable Bitmap.Config r8) {
        monitor-enter(this);
        d(r8);     // Catch: Throwable -> L20
        j r0 = this.a;     // Catch: Throwable -> L20
        if (r8 == null) goto L6;
        Bitmap.Config r1 = r8;
    L7:
        Bitmap r2 = r0.d(r6, r7, r1);     // Catch: Throwable -> L20
        if (r2 == null) goto L10;
        this.g++;     // Catch: Throwable -> L20
        this.f -= (long) this.a.a(r2);     // Catch: Throwable -> L20
        this.d.b(r2);     // Catch: Throwable -> L20
        o(r2);     // Catch: Throwable -> L20
    L15:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L17;
        com.opensource.svgaplayer.utils.log.d.f("LruBitmapPool", "Get bitmap=" + this.a.c(r6, r7, r8));     // Catch: Throwable -> L20
    L17:
        g();     // Catch: Throwable -> L20
        monitor-exit(this);
        return r2;
    L10:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L12;
        com.opensource.svgaplayer.utils.log.d.a("LruBitmapPool", "Missing bitmap=" + this.a.c(r6, r7, r8));     // Catch: Throwable -> L20
    L12:
        this.h++;     // Catch: Throwable -> L20
        goto L15
    L6:
        r1 = k;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    private static void n(Bitmap r1) {
        r1.setPremultiplied(true);
    }

    private static void o(Bitmap r1) {
        r1.setHasAlpha(true);
        n(r1);
    }

    private synchronized void p(long r6) {
        monitor-enter(this);
    L23:
    L20:
        th = move-exception;
        throw th;
    L4:
        if (this.f <= r6) goto L18;
        Bitmap r0 = this.a.removeLast();     // Catch: Throwable -> L20
        if (r0 == null) goto L8;
        this.d.b(r0);     // Catch: Throwable -> L20
        this.f -= (long) this.a.a(r0);     // Catch: Throwable -> L20
        this.j++;     // Catch: Throwable -> L20
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L16;
        com.opensource.svgaplayer.utils.log.d.a("LruBitmapPool", "Evicting bitmap=" + this.a.e(r0));     // Catch: Throwable -> L20
    L16:
        g();     // Catch: Throwable -> L20
        r0.recycle();     // Catch: Throwable -> L20
        goto L23
    L8:
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L10;
        Log.w("LruBitmapPool", "Size mismatch, resetting");     // Catch: Throwable -> L20
        h();     // Catch: Throwable -> L20
    L10:
        this.f = 0;     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L18:
        monitor-exit(this);
    }

    @Override // com.opensource.svgaplayer.recycle.d
    public void a() {
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L5;
        com.opensource.svgaplayer.utils.log.d.a("LruBitmapPool", "clearMemory");
    L5:
        p(0);
    }

    @Override // com.opensource.svgaplayer.recycle.d
    public synchronized void b(Bitmap r6) {
        monitor-enter(this);
        if (r6 != null) goto L12;
        if (com.opensource.svgaplayer.d.l() == true) goto L10;
        com.opensource.svgaplayer.utils.log.d.b("LruBitmapPool", "Bitmap must not be null");     // Catch: Throwable -> L36
        monitor-exit(this);
        return;
    L10:
        throw new NullPointerException("Bitmap must not be null");     // Catch: Throwable -> L36
    L12:
        if (r6.isRecycled() == false) goto L21;
        if (com.opensource.svgaplayer.d.l() == true) goto L19;
        com.opensource.svgaplayer.utils.log.d.b("LruBitmapPool", "Cannot pool recycled bitmap");     // Catch: Throwable -> L36
        monitor-exit(this);
        return;
    L19:
        throw new IllegalStateException("Cannot pool recycled bitmap");     // Catch: Throwable -> L36
    L21:
        if (r6.isMutable() == true) goto L23;
    L33:
        com.opensource.svgaplayer.utils.log.e.c();     // Catch: Throwable -> L36
        r6.recycle();     // Catch: Throwable -> L36
        monitor-exit(this);
        return;
    L23:
        if (this.a.a(r6) > this.e) goto L33;
        if (this.b.contains(r6.getConfig()) == false) goto L33;
        int r0 = this.a.a(r6);     // Catch: Throwable -> L36
        this.a.b(r6);     // Catch: Throwable -> L36
        this.d.a(r6);     // Catch: Throwable -> L36
        this.i++;     // Catch: Throwable -> L36
        this.f += (long) r0;     // Catch: Throwable -> L36
        if (com.opensource.svgaplayer.utils.log.e.c() == false) goto L30;
        com.opensource.svgaplayer.utils.log.d.f("LruBitmapPool", "Put bitmap in pool=" + this.a.e(r6));     // Catch: Throwable -> L36
    L30:
        g();     // Catch: Throwable -> L36
        i();     // Catch: Throwable -> L36
        monitor-exit(this);
        return;
    L36:
        th = move-exception;
        throw th;
    }

    @Override // com.opensource.svgaplayer.recycle.d
    public void c() {
        if (com.opensource.svgaplayer.utils.log.e.d() == false) goto L5;
        com.opensource.svgaplayer.utils.log.d.e("LruBitmapPool", "trimHalfMemory");
    L5:
        p(m() / 2);
    }

    @Override // com.opensource.svgaplayer.recycle.d
    @NonNull
    public Bitmap e(int r2, int r3, Bitmap.Config r4) {
        Bitmap r0 = l(r2, r3, r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return f(r2, r3, r4);
    }

    public long m() {
        return this.e;
    }
}
