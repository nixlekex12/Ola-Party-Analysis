package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgoj {
    private static final Logger zza = null;
    private static final zzgoj zzb = null;
    private final ConcurrentMap zzc;
    private final ConcurrentMap zzd;

    static {
        zza = Logger.getLogger(zzgoj.class.getName());
        zzb = new zzgoj();
    }

    public zzgoj() {
        this.zzc = new ConcurrentHashMap();
        this.zzd = new ConcurrentHashMap();
    }

    public static zzgoj zzc() {
        return zzb;
    }

    private final synchronized zzghj zzg(String r3) throws GeneralSecurityException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzc.containsKey(r3) == false) goto L9;
        zzghj r4 = (zzghj) this.zzc.get(r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r4;
    L9:
        throw new GeneralSecurityException("No key manager found for key type ".concat(String.valueOf(r3)));     // Catch: Throwable -> L10
    }

    private final synchronized void zzh(zzghj r6, boolean r7, boolean r8) throws GeneralSecurityException {
        monitor-enter(this);
        String r9 = ((zzgos) r6).zza;     // Catch: Throwable -> L20
        if (this.zzd.containsKey(r9) == true) goto L6;
    L10:
        zzghj r10 = (zzghj) this.zzc.get(r9);     // Catch: Throwable -> L20
        if (r10 != null) goto L13;
    L17:
        this.zzc.putIfAbsent(r9, r6);     // Catch: Throwable -> L20
        this.zzd.put(r9, Boolean.TRUE);     // Catch: Throwable -> L20
        monitor-exit(this);
        return;
    L13:
        if (r10.getClass().equals(r6.getClass()) == true) goto L17;
        zza.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(r9));     // Catch: Throwable -> L20
        throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", new Object[]{r9, r10.getClass().getName(), r6.getClass().getName()}));     // Catch: Throwable -> L20
    L6:
        if (((Boolean) this.zzd.get(r9)).booleanValue() == true) goto L10;
        throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(r9));     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        throw th;
    }

    public final zzghj zza(String r5, Class r6) throws GeneralSecurityException {
        zzghj r7 = zzg(r5);
        if (r7.zzb().equals(r6) == false) goto L6;
        return r7;
    L6:
        throw new GeneralSecurityException("Primitive type " + r6.getName() + " not supported by key manager of type " + String.valueOf(r7.getClass()) + ", which only supports: " + r7.zzb().toString());
    }

    public final zzghj zzb(String r1) throws GeneralSecurityException {
        return zzg(r1);
    }

    public final synchronized void zzd(zzghj r1, boolean r2) throws GeneralSecurityException {
        monitor-enter(this);
        zzf(r1, 1, true);     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zze(String r2) {
        return ((Boolean) this.zzd.get(r2)).booleanValue();
    }

    public final synchronized void zzf(zzghj r1, int r2, boolean r3) throws GeneralSecurityException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (zzgoc.zza(r2) == false) goto L9;
        zzh(r1, false, true);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L9:
        throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");     // Catch: Throwable -> L10
    }
}
