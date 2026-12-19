package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdef extends zzdez implements zzbkh {
    public zzdef(Set r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzbkh
    public final synchronized void zzb(final String r2, final String r3) {
        monitor-enter(this);
        zzq(new zzdee(r2, r3));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
