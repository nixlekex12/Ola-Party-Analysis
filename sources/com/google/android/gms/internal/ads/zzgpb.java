package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgpb {
    public static final /* synthetic */ int zza = 0;
    private static final zzgpa zzb = null;
    private static final zzgpb zzc = null;
    private final Map zzd;

    static {
        zzb = new zzgoz();
        zzc = zze();
    }

    public zzgpb() {
        this.zzd = new HashMap();
    }

    public static zzgpb zzb() {
        return zzc;
    }

    private final synchronized zzghi zzd(zzghx r3, @Nullable Integer r4) throws GeneralSecurityException {
        monitor-enter(this);
        zzgpa r0 = (zzgpa) this.zzd.get(r3.getClass());     // Catch: Throwable -> L10
        if (r0 == null) goto L9;
        zzghi r5 = r0.zza(r3, r4);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r5;
    L9:
        throw new GeneralSecurityException("Cannot create a new key for parameters " + r3.toString() + ": no key creator for this class was registered.");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    private static zzgpb zze() {
        zzgpb r0 = new zzgpb();
        r0.zzc(zzb, zzgov.class);     // Catch: GeneralSecurityException -> L5
        return r0;
    L5:
        e = move-exception;
        throw new IllegalStateException("unexpected error.", e);
    }

    public final zzghi zza(zzghx r1, @Nullable Integer r2) throws GeneralSecurityException {
        return zzd(r1, r2);
    }

    public final synchronized void zzc(zzgpa r3, Class r4) throws GeneralSecurityException {
        monitor-enter(this);
        zzgpa r0 = (zzgpa) this.zzd.get(r4);     // Catch: Throwable -> L13
        if (r0 != null) goto L6;
    L10:
        this.zzd.put(r4, r3);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L6:
        if (r0.equals(r3) == true) goto L10;
        throw new GeneralSecurityException("Different key creator for parameters class " + r4.toString() + " already inserted");     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }
}
