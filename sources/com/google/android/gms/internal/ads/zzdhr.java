package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdhr extends zzdez implements zzbmg {
    public zzdhr(Set r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzbmg
    public final void zza(final zzbyt r2) {
        zzq(new zzdhq(r2));
    }

    @Override // com.google.android.gms.internal.ads.zzbmg
    public final void zzb() {
        zzq(new zzdhp());
    }

    @Override // com.google.android.gms.internal.ads.zzbmg
    public final synchronized void zzc() {
        monitor-enter(this);
        zzq(new zzdho());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
