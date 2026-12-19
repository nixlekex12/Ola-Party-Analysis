package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzot implements zzos {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzd("measurement.id.lifecycle.app_in_background_parameter", 0);
        zzb = r0.zzf("measurement.lifecycle.app_backgrounded_tracking", true);
        zzc = r0.zzf("measurement.lifecycle.app_in_background_parameter", false);
        zzd = r0.zzd("measurement.id.lifecycle.app_backgrounded_tracking", 0);
    }

    public zzot() {
    }

    @Override // com.google.android.gms.internal.measurement.zzos
    public final boolean zza() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }
}
