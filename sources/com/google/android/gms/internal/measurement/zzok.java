package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzok implements zzoj {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzf("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        zzb = r0.zzf("measurement.audience.refresh_event_count_filters_timestamp", false);
        zzc = r0.zzf("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        zzd = r0.zzf("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    public zzok() {
    }

    @Override // com.google.android.gms.internal.measurement.zzoj
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzoj
    public final boolean zzb() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoj
    public final boolean zzc() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzoj
    public final boolean zzd() {
        return ((Boolean) zzd.zzb()).booleanValue();
    }
}
