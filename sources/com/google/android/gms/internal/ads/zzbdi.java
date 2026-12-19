package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import androidx.annotation.Nullable;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbdi {

    @Nullable
    private zzbcx zza;
    private boolean zzb;
    private final Context zzc;
    private final Object zzd;

    zzbdi(Context r2) {
        this.zzd = new Object();
        this.zzc = r2;
    }

    static /* bridge */ /* synthetic */ zzbcx zza(zzbdi r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Object zzb(zzbdi r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzd(zzbdi r0, boolean r1) {
        r0.zzb = true;
    }

    static /* bridge */ /* synthetic */ void zze(zzbdi r2) {
        Object r0 = r2.zzd;
        monitor-enter(r0);
        zzbcx r1 = r2.zza;     // Catch: Throwable -> L11
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L8:
        r1.disconnect();     // Catch: Throwable -> L11
        r2.zza = null;     // Catch: Throwable -> L11
        Binder.flushPendingCommands();     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    static /* bridge */ /* synthetic */ boolean zzf(zzbdi r0) {
        return r0.zzb;
    }

    final Future zzc(zzbcy r7) {
        zzbdc r0 = new zzbdc(this);
        zzbdg r1 = new zzbdg(this, r7, r0);
        zzbdh r8 = new zzbdh(this, r0);
        Object r2 = this.zzd;
        monitor-enter(r2);
        zzbcx r3 = new zzbcx(this.zzc, com.google.android.gms.ads.internal.zzu.zzt().zzb(), r1, r8);     // Catch: Throwable -> L7
        this.zza = r3;     // Catch: Throwable -> L7
        r3.checkAvailabilityAndConnect();     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
        return r0;
    L7:
        th = move-exception;
        throw th;
    }
}
