package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfiw implements zzczo {
    private final HashSet zza;
    private final Context zzb;
    private final zzccc zzc;

    public zzfiw(Context r2, zzccc r3) {
        this.zza = new HashSet();
        this.zzb = r2;
        this.zzc = r3;
    }

    public final Bundle zzb() {
        return this.zzc.zzn(this.zzb, this);
    }

    public final synchronized void zzc(HashSet r2) {
        monitor-enter(this);
        this.zza.clear();     // Catch: Throwable -> L6
        this.zza.addAll(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final synchronized void zzdB(com.google.android.gms.ads.internal.client.zze r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (r2.zza == 3) goto L8;
        this.zzc.zzl(this.zza);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }
}
