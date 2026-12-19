package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zznj implements zzni {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.androidId.delete_feature", true);
        zzb = r0.zzf("measurement.log_androidId_enabled", false);
    }

    public zznj() {
    }

    @Override // com.google.android.gms.internal.measurement.zzni
    public final boolean zza() {
        return ((Boolean) zza.zzb()).booleanValue();
    }
}
