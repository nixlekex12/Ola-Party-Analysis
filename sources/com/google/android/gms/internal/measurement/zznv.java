package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zznv implements zznu {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.client.consent_state_v1", true);
        zzb = r0.zzf("measurement.client.3p_consent_state_v1", true);
        zzc = r0.zzf("measurement.service.consent_state_v1_W36", true);
        zzd = r0.zzd("measurement.service.storage_consent_support_version", 203600);
    }

    public zznv() {
    }

    @Override // com.google.android.gms.internal.measurement.zznu
    public final long zza() {
        return ((Long) zzd.zzb()).longValue();
    }
}
