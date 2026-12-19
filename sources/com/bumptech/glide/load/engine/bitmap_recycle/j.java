package com.bumptech.glide.load.engine.bitmap_recycle;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class j implements d {
    private static final Bitmap.Config k = null;
    private final k a;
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

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.j.a
        public void a(Bitmap r1) {
        }

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.j.a
        public void b(Bitmap r1) {
        }
    }

    static {
        k = Bitmap.Config.ARGB_8888;
    }

    public j(long r3) {
        this(r3, l(), k());
    }

    j(long r1, k r3, Set<Bitmap.Config> r4) {
        this.c = r1;
        this.e = r1;
        this.a = r3;
        this.b = r4;
        this.d = new b();
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static void f(Bitmap.Config r3) {
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        return;
    L6:
        if (r3 == Bitmap.Config.HARDWARE) goto L9;
        return;
    L9:
        throw new IllegalArgumentException("Cannot create a mutable Bitmap with config: " + r3 + ". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
    }

    @NonNull
    private static Bitmap g(int r0, int r1, @Nullable Bitmap.Config r2) {
        if (r2 != null) goto L6;
        r2 = k;
    L6:
        return Bitmap.createBitmap(r0, r1, r2);
    }

    private void h() {
        if (com.bumptech.glide.util.m.u("LruBitmapPool", 2) == false) goto L6;
        i();
        return;
    }

    private void i() {
    }

    private void j() {
        r(this.e);
    }

    @TargetApi(AvailableCode.ERROR_NO_ACTIVITY)
    private static Set<Bitmap.Config> k() {
        HashSet r0 = new HashSet(Arrays.asList(Bitmap.Config.values()));
        int r1 = Build.VERSION.SDK_INT;
        r0.add(null);
        if (r1 < 26) goto L6;
        r0.remove(Bitmap.Config.HARDWARE);
    L6:
        return Collections.unmodifiableSet(r0);
    }

    private static k l() {
        return new m();
    }

    @Nullable
    private synchronized Bitmap m(int r3, int r4, @Nullable Bitmap.Config r5) {
        monitor-enter(this);
        f(r5);     // Catch: Throwable -> L14
        k r0 = this.a;     // Catch: Throwable -> L14
        if (r5 != null) goto L7;
        r5 = k;     // Catch: Throwable -> L14
    L7:
        Bitmap r6 = r0.d(r3, r4, r5);     // Catch: Throwable -> L14
        if (r6 != null) goto L10;
        com.bumptech.glide.util.m.u("LruBitmapPool", 3);     // Catch: Throwable -> L14
        this.h++;     // Catch: Throwable -> L14
    L11:
        com.bumptech.glide.util.m.u("LruBitmapPool", 2);     // Catch: Throwable -> L14
        h();     // Catch: Throwable -> L14
        monitor-exit(this);
        return r6;
    L10:
        this.g++;     // Catch: Throwable -> L14
        this.f -= (long) this.a.a(r6);     // Catch: Throwable -> L14
        this.d.b(r6);     // Catch: Throwable -> L14
        p(r6);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    private static void o(Bitmap r1) {
        r1.setPremultiplied(true);
    }

    private static void p(Bitmap r1) {
        r1.setHasAlpha(true);
        o(r1);
    }

    private synchronized void r(long r6) {
        monitor-enter(this);
    L20:
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this.f <= r6) goto L15;
        Bitmap r0 = this.a.removeLast();     // Catch: Throwable -> L17
        if (r0 == null) goto L8;
        this.d.b(r0);     // Catch: Throwable -> L17
        this.f -= (long) this.a.a(r0);     // Catch: Throwable -> L17
        this.j++;     // Catch: Throwable -> L17
        com.bumptech.glide.util.m.u("LruBitmapPool", 3);     // Catch: Throwable -> L17
        h();     // Catch: Throwable -> L17
        r0.recycle();     // Catch: Throwable -> L17
        goto L20
    L8:
        if (com.bumptech.glide.util.m.u("LruBitmapPool", 5) == false) goto L10;
        Log.w("LruBitmapPool", "Size mismatch, resetting");     // Catch: Throwable -> L17
        i();     // Catch: Throwable -> L17
    L10:
        this.f = 0;     // Catch: Throwable -> L17
        monitor-exit(this);
        return;
    L15:
        monitor-exit(this);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public void a() {
        com.bumptech.glide.util.m.u("LruBitmapPool", 3);
        int r2 = 0;
    L3:
        Bitmap r3 = this.a.removeLast();
        if (r3 == null) goto L6;
        r2 = r2 + 1;
        if (r2 > 500) goto L12;
        q(r3);
        this.j++;
        com.bumptech.glide.util.m.u("LruBitmapPool", 3);
        h();
        r3.recycle();
        goto L3
    L12:
        r(0);
        this.f = 0;
        return;
    L6:
        if (com.bumptech.glide.util.m.u("LruBitmapPool", 5) == false) goto L8;
        Log.w("LruBitmapPool", "Size mismatch, resetting");
        i();
    L8:
        this.f = 0;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    public synchronized void b(Bitmap r7) {
        monitor-enter(this);
        if (r7 == null) goto L28;
        if (r7.isRecycled() == false) goto L13;
        if (RuntimeContextKt.g() == true) goto L11;
        monitor-exit(this);
        return;
    L11:
        throw new IllegalStateException("Cannot pool recycled bitmap");     // Catch: Throwable -> L25
    L13:
        if (r7.isMutable() == true) goto L15;
    L22:
        com.bumptech.glide.util.m.u("LruBitmapPool", 2);     // Catch: Throwable -> L25
        r7.recycle();     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L15:
        if (this.a.a(r7) > this.e) goto L22;
        if (this.b.contains(r7.getConfig()) == false) goto L22;
        int r0 = this.a.a(r7);     // Catch: Throwable -> L25
        this.a.b(r7);     // Catch: Throwable -> L25
        this.d.a(r7);     // Catch: Throwable -> L25
        this.i++;     // Catch: Throwable -> L25
        this.f += (long) r0;     // Catch: Throwable -> L25
        com.bumptech.glide.util.m.u("LruBitmapPool", 2);     // Catch: Throwable -> L25
        h();     // Catch: Throwable -> L25
        j();     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L28:
        throw new NullPointerException("Bitmap must not be null");     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @SuppressLint({"InlinedApi"})
    public void c(int r5) {
        com.bumptech.glide.util.m.u("LruBitmapPool", 3);
        if (r5 < 40) goto L5;
    L12:
        a();
        return;
    L5:
        if (Build.VERSION.SDK_INT < 23) goto L8;
        if (r5 >= 20) goto L12;
    L8:
        if (r5 < 20) goto L10;
    L11:
        r(n() / 2);
        return;
    L10:
        if (r5 == 15) goto L11;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @NonNull
    public Bitmap d(int r2, int r3, Bitmap.Config r4) {
        Bitmap r0 = m(r2, r3, r4);
        if (r0 == null) goto L6;
        r0.eraseColor(0);
        return r0;
    L6:
        return g(r2, r3, r4);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.d
    @NonNull
    public Bitmap e(int r2, int r3, Bitmap.Config r4) {
        Bitmap r0 = m(r2, r3, r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return g(r2, r3, r4);
    }

    public long n() {
        return this.e;
    }

    protected void q(Bitmap r2) {
        this.d.b(r2);
    }
}
