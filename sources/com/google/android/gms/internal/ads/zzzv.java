package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzv {
    private int zza;
    private int zzb;
    private int zzc;
    private zzzo[] zzd;

    public zzzv(boolean r1, int r2) {
        this.zzd = new zzzo[100];
    }

    public final synchronized int zza() {
        monitor-enter(this);
        int r0 = this.zzb * 65536;
        monitor-exit(this);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized zzzo zzb() {
        monitor-enter(this);
        this.zzb++;     // Catch: Throwable -> L16
        int r0 = this.zzc;     // Catch: Throwable -> L16
        if (r0 <= 0) goto L8;
        zzzo[] r1 = this.zzd;     // Catch: Throwable -> L16
        int r2 = r0 - 1;     // Catch: Throwable -> L16
        this.zzc = r2;     // Catch: Throwable -> L16
        zzzo r3 = r1[r2];     // Catch: Throwable -> L16
        r3.getClass();
        r1[r2] = null;     // Catch: Throwable -> L16
    L10:
        monitor-exit(this);
        return r3;
    L8:
        r3 = new zzzo(new byte[65536], 0);     // Catch: Throwable -> L16
        int r4 = this.zzb;     // Catch: Throwable -> L16
        zzzo[] r5 = this.zzd;     // Catch: Throwable -> L16
        int r6 = r5.length;     // Catch: Throwable -> L16
        if (r4 <= r6) goto L10;
        this.zzd = (zzzo[]) Arrays.copyOf(r5, r6 + r6);     // Catch: Throwable -> L16
        monitor-exit(this);
        return r3;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc(zzzo r4) {
        monitor-enter(this);
        zzzo[] r0 = this.zzd;     // Catch: Throwable -> L6
        int r1 = this.zzc;     // Catch: Throwable -> L6
        this.zzc = r1 + 1;     // Catch: Throwable -> L6
        r0[r1] = r4;     // Catch: Throwable -> L6
        this.zzb--;     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(@Nullable zzzp r4) {
        monitor-enter(this);
    L3:
        if (r4 == null) goto L5;
        zzzo[] r0 = this.zzd;     // Catch: Throwable -> L8
        int r1 = this.zzc;     // Catch: Throwable -> L8
        this.zzc = r1 + 1;     // Catch: Throwable -> L8
        r0[r1] = r4.zzc();     // Catch: Throwable -> L8
        this.zzb--;     // Catch: Throwable -> L8
        r4 = r4.zzd();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    L5:
        notifyAll();     // Catch: Throwable -> L8
        monitor-exit(this);
    }

    public final synchronized void zze() {
        monitor-enter(this);
        zzf(0);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzf(int r2) {
        monitor-enter(this);
        int r0 = this.zza;     // Catch: Throwable -> L10
        this.zza = r2;     // Catch: Throwable -> L10
        if (r2 >= r0) goto L8;
        zzg();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzg() {
        monitor-enter(this);
        int r1 = this.zza;     // Catch: Throwable -> L11
        int r2 = zzgd.zza;     // Catch: Throwable -> L11
        int r0 = Math.max(0, ((r1 + 65535) / 65536) - this.zzb);     // Catch: Throwable -> L11
        int r3 = this.zzc;     // Catch: Throwable -> L11
        if (r0 < r3) goto L8;
        monitor-exit(this);
        return;
    L8:
        Arrays.fill(this.zzd, r0, r3, null);     // Catch: Throwable -> L11
        this.zzc = r0;     // Catch: Throwable -> L11
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
