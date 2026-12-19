package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpr implements zzpq {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = r0.zzf("measurement.collection.enable_session_stitching_token.client.dev", false);
        zzb = r0.zzf("measurement.collection.enable_session_stitching_token.service", false);
    }

    public zzpr() {
    }

    @Override // com.google.android.gms.internal.measurement.zzpq
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzpq
    public final boolean zzb() {
        return ((Boolean) zza.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzpq
    public final boolean zzc() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }
}
