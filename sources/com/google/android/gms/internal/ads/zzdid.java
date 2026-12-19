package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdid extends zzdez {
    private boolean zzb;

    protected zzdid(Set r1) {
        super(r1);
    }

    public final void zza() {
        zzq(new zzdia());
    }

    public final void zzb() {
        zzq(new zzdhz());
    }

    public final synchronized void zzc() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb == true) goto L6;
        zzq(new zzdib());     // Catch: Throwable -> L9
        this.zzb = true;     // Catch: Throwable -> L9
    L6:
        zzq(new zzdic());     // Catch: Throwable -> L9
        monitor-exit(this);
    }

    public final synchronized void zzd() {
        monitor-enter(this);
        zzq(new zzdib());     // Catch: Throwable -> L6
        this.zzb = true;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
