package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgpl {
    private static final zzgpl zza = null;
    private final AtomicReference zzb;

    static {
        zza = (zzgpl) zzgqz.zza(new zzgpj());
    }

    public zzgpl() {
        this.zzb = new AtomicReference(new zzgqx(new zzgqr(), null));
    }

    public static zzgpl zzc() {
        return zza;
    }

    public final zzghi zza(zzgqq r2, @Nullable zzgic r3) throws GeneralSecurityException {
        return ((zzgqx) this.zzb.get()).zza(r2, r3);
    }

    public final zzghx zzb(zzgqq r2) throws GeneralSecurityException {
        return ((zzgqx) this.zzb.get()).zzb(r2);
    }

    public final zzgqq zzd(zzghi r2, Class r3, @Nullable zzgic r4) throws GeneralSecurityException {
        return ((zzgqx) this.zzb.get()).zzc(r2, r3, r4);
    }

    public final zzgqq zze(zzghx r2, Class r3) throws GeneralSecurityException {
        return ((zzgqx) this.zzb.get()).zzd(r2, r3);
    }

    public final synchronized void zzf(zzgon r3) throws GeneralSecurityException {
        monitor-enter(this);
        zzgqr r0 = new zzgqr((zzgqx) this.zzb.get());     // Catch: Throwable -> L6
        r0.zza(r3);     // Catch: Throwable -> L6
        zzgqx r4 = new zzgqx(r0, null);     // Catch: Throwable -> L6
        this.zzb.set(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzg(zzgor r3) throws GeneralSecurityException {
        monitor-enter(this);
        zzgqr r0 = new zzgqr((zzgqx) this.zzb.get());     // Catch: Throwable -> L6
        r0.zzb(r3);     // Catch: Throwable -> L6
        zzgqx r4 = new zzgqx(r0, null);     // Catch: Throwable -> L6
        this.zzb.set(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzh(zzgpq r3) throws GeneralSecurityException {
        monitor-enter(this);
        zzgqr r0 = new zzgqr((zzgqx) this.zzb.get());     // Catch: Throwable -> L6
        r0.zzc(r3);     // Catch: Throwable -> L6
        zzgqx r4 = new zzgqx(r0, null);     // Catch: Throwable -> L6
        this.zzb.set(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzi(zzgpu r3) throws GeneralSecurityException {
        monitor-enter(this);
        zzgqr r0 = new zzgqr((zzgqx) this.zzb.get());     // Catch: Throwable -> L6
        r0.zzd(r3);     // Catch: Throwable -> L6
        zzgqx r4 = new zzgqx(r0, null);     // Catch: Throwable -> L6
        this.zzb.set(r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean zzj(zzgqq r2) {
        return ((zzgqx) this.zzb.get()).zzi(r2);
    }

    public final boolean zzk(zzgqq r2) {
        return ((zzgqx) this.zzb.get()).zzj(r2);
    }
}
