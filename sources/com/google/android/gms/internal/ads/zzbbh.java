package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbh {
    private final Object zza;
    private zzbbf zzb;
    private boolean zzc;

    public zzbbh() {
        this.zza = new Object();
        this.zzb = null;
        this.zzc = false;
    }

    @Nullable
    public final Activity zza() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzbbf r1 = this.zzb;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        Activity r2 = r1.zza();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final Context zzb() {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzbbf r1 = this.zzb;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        Context r2 = r1.zzb();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public final void zzc(zzbbg r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb != null) goto L7;
        this.zzb = new zzbbf();     // Catch: Throwable -> L10
    L7:
        this.zzb.zzf(r3);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    public final void zzd(Context r4) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == true) goto L21;
        Context r1 = r4.getApplicationContext();     // Catch: Throwable -> L23
        if (r1 != null) goto L10;
        r1 = r4;
    L10:
        if ((r1 instanceof Application) == false) goto L12;
        Application r2 = (Application) r1;     // Catch: Throwable -> L23
    L13:
        if (r2 != null) goto L18;
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Can not cast Context to Application");     // Catch: Throwable -> L23
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L18:
        if (this.zzb != null) goto L20;
        this.zzb = new zzbbf();     // Catch: Throwable -> L23
    L20:
        this.zzb.zzg(r2, r4);     // Catch: Throwable -> L23
        this.zzc = true;     // Catch: Throwable -> L23
        goto L21
    L12:
        r2 = null;
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
    }

    public final void zze(zzbbg r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
        zzbbf r1 = this.zzb;     // Catch: Throwable -> L11
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        r1.zzh(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
