package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoh implements zzog {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.client.consent.suppress_1p_in_ga4f_install", true);
        zzb = r0.zzf("measurement.client.consent.gmpappid_worker_thread_fix", true);
    }

    public zzoh() {
    }

    @Override // com.google.android.gms.internal.measurement.zzog
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzog
    public final boolean zzb() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }
}
