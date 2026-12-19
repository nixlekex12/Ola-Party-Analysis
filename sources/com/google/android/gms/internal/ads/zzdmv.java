package com.google.android.gms.internal.ads;

import android.view.GestureDetector;
import android.view.MotionEvent;
import androidx.annotation.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdmv implements GestureDetector.OnGestureListener {

    @GuardedBy
    private final zzdlo zza;
    private final zzdmp zzb;

    zzdmv(zzdlo r1, zzdmp r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent r1) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onFling(MotionEvent r7, MotionEvent r8, float r9, float r10) {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == null) goto L26;
        int r3 = -1;
        if (Math.abs(r9) <= Math.abs(r10)) goto L15;
        if (r9 <= 0.0f) goto L12;
        int r11 = (int) (((r8.getX() - r7.getX()) / r9) * 1000.0f);     // Catch: Throwable -> L28
        r3 = 1;
    L22:
        if (r3 != this.zza.zza()) goto L26;
        this.zza.zzE(this.zzb.zzr(), r11);     // Catch: Throwable -> L28
        monitor-exit(this);
        return false;
    L12:
        if (r9 >= 0.0f) goto L20;
        r11 = (int) (((r8.getX() - r7.getX()) / r9) * 1000.0f);     // Catch: Throwable -> L28
        r3 = 2;
    L20:
        r11 = 0;
        goto L22
    L15:
        if (r10 <= 0.0f) goto L18;
        r11 = (int) (((r8.getY() - r7.getY()) / r10) * 1000.0f);     // Catch: Throwable -> L28
        r3 = 8;
        goto L22
    L18:
        if (r10 >= 0.0f) goto L20;
        r11 = (int) (((r8.getY() - r7.getY()) / r10) * 1000.0f);     // Catch: Throwable -> L28
        r3 = 4;
    L26:
        monitor-exit(this);
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent r1) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent r1, MotionEvent r2, float r3, float r4) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent r1) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final synchronized boolean onSingleTapUp(MotionEvent r1) {
        monitor-enter(this);
        monitor-exit(this);
        return false;
    }
}
