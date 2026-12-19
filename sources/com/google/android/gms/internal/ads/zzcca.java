package com.google.android.gms.internal.ads;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcca {
    private BigInteger zza;
    private String zzb;

    public zzcca() {
        this.zza = BigInteger.ONE;
        this.zzb = "0";
    }

    public final synchronized String zza() {
        monitor-enter(this);
        String r0 = this.zza.toString();     // Catch: Throwable -> L6
        this.zza = this.zza.add(BigInteger.ONE);     // Catch: Throwable -> L6
        this.zzb = r0;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized String zzb() {
        monitor-enter(this);
        String r0 = this.zzb;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
