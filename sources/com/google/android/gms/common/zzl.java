package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzl extends zzj {
    private static final WeakReference zza = null;
    private WeakReference zzb;

    static {
        zza = new WeakReference(null);
    }

    zzl(byte[] r1) {
        super(r1);
        this.zzb = zza;
    }

    protected abstract byte[] zzb();

    @Override // com.google.android.gms.common.zzj
    final byte[] zzf() {
        monitor-enter(this);
        byte[] r0 = (byte[]) this.zzb.get();     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = zzb();     // Catch: Throwable -> L8
        this.zzb = new WeakReference(r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }
}
