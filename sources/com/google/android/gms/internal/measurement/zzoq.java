package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoq implements zzop {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.sdk.collection.enable_extend_user_property_size", true);
        zzb = r0.zzf("measurement.sdk.collection.last_deep_link_referrer2", true);
        zzc = r0.zzf("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        zzd = r0.zzd("measurement.id.sdk.collection.last_deep_link_referrer2", 0);
    }

    public zzoq() {
    }

    @Override // com.google.android.gms.internal.measurement.zzop
    public final boolean zza() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }
}
