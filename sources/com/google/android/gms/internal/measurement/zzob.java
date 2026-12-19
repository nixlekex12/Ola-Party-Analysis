package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzob implements zzoa {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = r0.zzf("measurement.collection.event_safelist", true);
        zzb = r0.zzf("measurement.service.store_null_safelist", true);
        zzc = r0.zzf("measurement.service.store_safelist", true);
    }

    public zzob() {
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    public final boolean zzb() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoa
    public final boolean zzc() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }
}
