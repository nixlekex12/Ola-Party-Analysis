package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpc implements zzpb {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.module.pixie.ees", true);
        zzb = r0.zzf("measurement.module.pixie.fix_array", true);
    }

    public zzpc() {
    }

    @Override // com.google.android.gms.internal.measurement.zzpb
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzpb
    public final boolean zzb() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }
}
