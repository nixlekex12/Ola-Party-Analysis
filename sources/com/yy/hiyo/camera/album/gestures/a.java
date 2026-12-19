package com.yy.hiyo.camera.album.gestures;

import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final AccelerateDecelerateInterpolator a;
    private float b;
    private long c;
    private float d;
    private boolean e;
    private float f;

    public a() {
        this.a = new AccelerateDecelerateInterpolator();
        this.e = true;
    }

    private final float d(float r1, float r2, float r3) {
        return r1 + ((r2 - r1) * r3);
    }

    public final void a() {
        if (this.e == false) goto L5;
        return;
    L5:
        long r0 = SystemClock.elapsedRealtime() - this.c;
        if (r0 < 300) goto L10;
        this.e = true;
        float r1 = this.d;
    L8:
        this.f = r1;
        return;
    L10:
        r1 = d(this.b, this.d, this.a.getInterpolation(r0 / 300));
        goto L8
    }

    public final void b() {
        this.e = true;
    }

    public final float c() {
        return this.f;
    }

    public final boolean e() {
        return this.e;
    }

    public final void f(float r3, float r4) {
        this.e = false;
        this.c = SystemClock.elapsedRealtime();
        this.b = r3;
        this.d = r4;
        this.f = r3;
    }
}
