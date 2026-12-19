package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpi implements zzph {
    public static final zzhy zza = null;
    public static final zzhy zzb = null;
    public static final zzhy zzc = null;
    public static final zzhy zzd = null;
    public static final zzhy zze = null;
    public static final zzhy zzf = null;
    public static final zzhy zzg = null;
    public static final zzhy zzh = null;
    public static final zzhy zzi = null;
    public static final zzhy zzj = null;
    public static final zzhy zzk = null;
    public static final zzhy zzl = null;
    public static final zzhy zzm = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zzb().zza();
        zza = r0.zzf("measurement.redaction.app_instance_id", true);
        zzb = r0.zzf("measurement.redaction.client_ephemeral_aiid_generation", true);
        zzc = r0.zzf("measurement.redaction.config_redacted_fields", true);
        zzd = r0.zzf("measurement.redaction.device_info", true);
        zze = r0.zzf("measurement.redaction.e_tag", true);
        zzf = r0.zzf("measurement.redaction.enhanced_uid", true);
        zzg = r0.zzf("measurement.redaction.populate_ephemeral_app_instance_id", true);
        zzh = r0.zzf("measurement.redaction.google_signals", true);
        zzi = r0.zzf("measurement.redaction.no_aiid_in_config_request", true);
        zzj = r0.zzf("measurement.redaction.upload_redacted_fields", true);
        zzk = r0.zzf("measurement.redaction.upload_subdomain_override", true);
        zzl = r0.zzf("measurement.redaction.user_id", true);
        zzm = r0.zzd("measurement.id.redaction", 0);
    }

    public zzpi() {
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzb() {
        return ((Boolean) zza.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzc() {
        return ((Boolean) zzb.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzd() {
        return ((Boolean) zzc.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zze() {
        return ((Boolean) zzd.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzf() {
        return ((Boolean) zze.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzg() {
        return ((Boolean) zzf.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzh() {
        return ((Boolean) zzg.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzi() {
        return ((Boolean) zzh.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzj() {
        return ((Boolean) zzi.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzk() {
        return ((Boolean) zzj.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzl() {
        return ((Boolean) zzk.zzb()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.zzph
    public final boolean zzm() {
        return ((Boolean) zzl.zzb()).booleanValue();
    }
}
