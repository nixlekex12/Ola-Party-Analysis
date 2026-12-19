package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoz implements zzoy {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;
    public static final zzhy zze = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.test.boolean_flag", false);
        zzb = r0.zzc("measurement.test.double_flag", -3.0d);
        zzc = r0.zzd("measurement.test.int_flag", -2);
        zzd = r0.zzd("measurement.test.long_flag", -1);
        zze = r0.zze("measurement.test.string_flag", "---");
    }

    public zzoz() {
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    public final double zza() {
        return ((Double) zzb.zzb()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    public final long zzb() {
        return ((Long) zzc.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    public final long zzc() {
        return ((Long) zzd.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    public final String zzd() {
        return (String) zze.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zzoy
    public final boolean zze() {
        return ((Boolean) zza.zzb()).booleanValue();
    }
}
