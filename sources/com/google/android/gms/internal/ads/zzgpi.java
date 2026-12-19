package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgpi {
    private static final zzgpi zza = null;
    private final AtomicReference zzb;

    static {
        zza = new zzgpi();
    }

    zzgpi() {
        this.zzb = new AtomicReference(new zzgqe(new zzgqa(null), null));
    }

    public static zzgpi zza() {
        return zza;
    }

    public final Class zzb(Class r2) throws GeneralSecurityException {
        return ((zzgqe) this.zzb.get()).zza(r2);
    }

    public final Object zzc(zzghi r2, Class r3) throws GeneralSecurityException {
        return ((zzgqe) this.zzb.get()).zzb(r2, r3);
    }

    public final Object zzd(zzgqk r2, Class r3) throws GeneralSecurityException {
        return ((zzgqe) this.zzb.get()).zzc(r2, r3);
    }

    public final synchronized void zze(zzgpy r4) throws GeneralSecurityException {
        monitor-enter(this);
        zzgqa r1 = new zzgqa((zzgqe) this.zzb.get(), null);     // Catch: Throwable -> L6
        r1.zza(r4);     // Catch: Throwable -> L6
        zzgqe r5 = new zzgqe(r1, null);     // Catch: Throwable -> L6
        this.zzb.set(r5);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzf(zzghy r4) throws GeneralSecurityException {
        monitor-enter(this);
        zzgqa r1 = new zzgqa((zzgqe) this.zzb.get(), null);     // Catch: Throwable -> L6
        r1.zzb(r4);     // Catch: Throwable -> L6
        zzgqe r5 = new zzgqe(r1, null);     // Catch: Throwable -> L6
        this.zzb.set(r5);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
