package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
final class zzly extends zzmd {
    private static final zzly zza = null;
    private final AtomicReference zzb;

    static {
        zza = new zzly(zzmd.zze());
    }

    zzly(zzmd r2) {
        this.zzb = new AtomicReference(r2);
    }

    public static final zzly zzb() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzmd
    public final zzla zza() {
        return ((zzmd) this.zzb.get()).zza();
    }

    @Override // com.google.android.libraries.places.internal.zzmd
    public final zzmq zzc() {
        return ((zzmd) this.zzb.get()).zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzmd
    public final boolean zzd(String r2, Level r3, boolean r4) {
        ((zzmd) this.zzb.get()).zzd(r2, r3, r4);
        return false;
    }
}
