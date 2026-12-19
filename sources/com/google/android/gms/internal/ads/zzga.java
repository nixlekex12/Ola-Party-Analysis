package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzga {
    private long[] zza;
    private Object[] zzb;
    private int zzc;
    private int zzd;

    public zzga() {
        throw null;
    }

    public zzga(int r2) {
        this.zza = new long[10];
        this.zzb = new Object[10];
    }

    @Nullable
    private final Object zzf() {
        if (this.zzd <= 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        Object[] r1 = this.zzb;
        int r2 = this.zzc;
        Object r3 = r1[r2];
        r1[r2] = null;
        this.zzc = (r2 + 1) % r1.length;
        this.zzd--;
        return r3;
    L5:
        r0 = false;
        goto L6
    }

    public final synchronized int zza() {
        monitor-enter(this);
        int r0 = this.zzd;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final synchronized Object zzb() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zzd == 0) goto L6;
        Object r0 = zzf();     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L6:
        monitor-exit(this);
        return null;
    }

    @Nullable
    public final synchronized Object zzc(long r7) {
        monitor-enter(this);
        Object r0 = null;
    L16:
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zzd <= 0) goto L11;
        if ((r7 - this.zza[this.zzc]) < 0) goto L11;
        r0 = zzf();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return r0;
    }

    public final synchronized void zzd(long r7, Object r9) {
        monitor-enter(this);
        int r0 = this.zzd;     // Catch: Throwable -> L18
        if (r0 > 0) goto L6;
    L8:
        int r1 = this.zzb.length;     // Catch: Throwable -> L18
        if (this.zzd < r1) goto L15;
        int r2 = r1 + r1;     // Catch: Throwable -> L18
        long[] r3 = new long[r2];     // Catch: Throwable -> L18
        Object[] r4 = new Object[r2];     // Catch: Throwable -> L18
        int r5 = this.zzc;     // Catch: Throwable -> L18
        int r6 = r1 - r5;     // Catch: Throwable -> L18
        System.arraycopy(this.zza, r5, r3, 0, r6);     // Catch: Throwable -> L18
        System.arraycopy(this.zzb, this.zzc, r4, 0, r6);     // Catch: Throwable -> L18
        int r8 = this.zzc;     // Catch: Throwable -> L18
        if (r8 <= 0) goto L14;
        System.arraycopy(this.zza, 0, r3, r6, r8);     // Catch: Throwable -> L18
        System.arraycopy(this.zzb, 0, r4, r6, this.zzc);     // Catch: Throwable -> L18
    L14:
        this.zza = r3;     // Catch: Throwable -> L18
        this.zzb = r4;     // Catch: Throwable -> L18
        this.zzc = 0;     // Catch: Throwable -> L18
    L15:
        int r10 = this.zzc;     // Catch: Throwable -> L18
        int r11 = this.zzd;     // Catch: Throwable -> L18
        Object[] r12 = this.zzb;     // Catch: Throwable -> L18
        int r13 = (r10 + r11) % r12.length;     // Catch: Throwable -> L18
        this.zza[r13] = r7;     // Catch: Throwable -> L18
        r12[r13] = r9;     // Catch: Throwable -> L18
        this.zzd = r11 + 1;     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L6:
        if (r7 > this.zza[((this.zzc + r0) - 1) % this.zzb.length]) goto L8;
        zze();     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    public final synchronized void zze() {
        monitor-enter(this);
        this.zzc = 0;     // Catch: Throwable -> L7
        this.zzd = 0;     // Catch: Throwable -> L7
        Arrays.fill(this.zzb, null);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
