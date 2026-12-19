package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzng implements zznf {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;
    public static final zzhy zze = null;
    public static final zzhy zzf = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = r0.zzf("measurement.adid_zero.app_instance_id_fix", true);
        zzb = r0.zzf("measurement.adid_zero.service", true);
        zzc = r0.zzf("measurement.adid_zero.adid_uid", true);
        zzd = r0.zzf("measurement.adid_zero.remove_lair_if_adidzero_false", true);
        zze = r0.zzf("measurement.adid_zero.remove_lair_if_userid_cleared", true);
        zzf = r0.zzf("measurement.adid_zero.remove_lair_on_id_value_change_only", true);
    }

    public zzng() {
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zzb() {
        return ((Boolean) zza.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zzc() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zzd() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zze() {
        return ((Boolean) zzd.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zzf() {
        return ((Boolean) zze.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznf
    public final boolean zzg() {
        return ((Boolean) zzf.zzb()).booleanValue();
    }
}
