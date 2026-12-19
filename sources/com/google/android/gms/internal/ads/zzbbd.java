package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbd {

    @VisibleForTesting
    int zza;
    private final Object zzb;
    private final List zzc;

    public zzbbd() {
        this.zzb = new Object();
        this.zzc = new LinkedList();
    }

    @Nullable
    public final zzbbc zza(boolean r9) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        zzbbc r2 = null;
        if (this.zzc.isEmpty() == false) goto L9;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Queue empty");     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return null;
    L9:
        int r4 = 0;
        if (this.zzc.size() < 2) goto L26;
        Iterator r10 = this.zzc.iterator();     // Catch: Throwable -> L32
        int r1 = Integer.MIN_VALUE;
        int r3 = 0;
    L13:
        if (r10.hasNext() == false) goto L23;
        zzbbc r5 = (zzbbc) r10.next();     // Catch: Throwable -> L32
        int r6 = r5.zzb();     // Catch: Throwable -> L32
        if (r6 <= r1) goto L17;
        r4 = r3;
    L17:
        if (r6 <= r1) goto L19;
        int r7 = r6;
    L20:
        if (r6 <= r1) goto L22;
        r2 = r5;
    L22:
        r3 = r3 + 1;     // Catch: Throwable -> L32
        r1 = r7;
        goto L13
    L19:
        r7 = r1;
        goto L20
    L23:
        this.zzc.remove(r4);     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        return r2;
    L26:
        zzbbc r8 = (zzbbc) this.zzc.get(0);     // Catch: Throwable -> L32
        if (r9 == false) goto L29;
        this.zzc.remove(0);     // Catch: Throwable -> L32
    L30:
        monitor-exit(r0);     // Catch: Throwable -> L32
        return r8;
    L29:
        r8.zzi();     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    public final void zzb(zzbbc r5) {
        Object r0 = this.zzb;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc.size() < 10) goto L7;
        com.google.android.gms.ads.internal.util.client.zzm.zze("Queue is full, current size = " + this.zzc.size());     // Catch: Throwable -> L10
        this.zzc.remove(0);     // Catch: Throwable -> L10
    L7:
        int r1 = this.zza;     // Catch: Throwable -> L10
        this.zza = r1 + 1;     // Catch: Throwable -> L10
        r5.zzj(r1);     // Catch: Throwable -> L10
        r5.zzn();     // Catch: Throwable -> L10
        this.zzc.add(r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    public final boolean zzc(zzbbc r6) {
        Object r0 = this.zzb;
        monitor-enter(r0);
        Iterator r1 = this.zzc.iterator();     // Catch: Throwable -> L28
    L6:
        if (r1.hasNext() == false) goto L25;
        zzbbc r2 = (zzbbc) r1.next();     // Catch: Throwable -> L28
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzP() == false) goto L10;
        if (com.google.android.gms.ads.internal.zzu.zzo().zzi().zzQ() == true) goto L6;
        if (r6.equals(r2) == true) goto L6;
        if (r2.zzf().equals(r6.zzf()) == false) goto L6;
        r1.remove();     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return true;
    L10:
        if (r6.equals(r2) == true) goto L6;
        if (r2.zzd().equals(r6.zzd()) == false) goto L6;
        r1.remove();     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        return true;
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L28
        return false;
    L28:
        th = move-exception;
        throw th;
    }

    public final boolean zzd(zzbbc r3) {
        Object r0 = this.zzb;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc.contains(r3) == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L12
        return true;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return false;
    }
}
