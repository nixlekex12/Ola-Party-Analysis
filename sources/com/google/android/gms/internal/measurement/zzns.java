package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final class zzns implements zznr {
    public static final zzhy zzA = null;
    public static final zzhy zzB = null;
    public static final zzhy zzC = null;
    public static final zzhy zzD = null;
    public static final zzhy zzE = null;
    public static final zzhy zzF = null;
    public static final zzhy zzG = null;
    public static final zzhy zzH = null;
    public static final zzhy zzI = null;
    public static final zzhy zzJ = null;
    public static final zzhy zzK = null;
    public static final zzhy zzL = null;
    public static final zzhy zzM = null;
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
    public static final zzhy zzn = null;
    public static final zzhy zzo = null;
    public static final zzhy zzp = null;
    public static final zzhy zzq = null;
    public static final zzhy zzr = null;
    public static final zzhy zzs = null;
    public static final zzhy zzt = null;
    public static final zzhy zzu = null;
    public static final zzhy zzv = null;
    public static final zzhy zzw = null;
    public static final zzhy zzx = null;
    public static final zzhy zzy = null;
    public static final zzhy zzz = null;

    static {
        zzhv r0 = new zzhv(zzho.zza("com.google.android.gms.measurement")).zza();
        zza = r0.zzd("measurement.ad_id_cache_time", 10000);
        zzb = r0.zzd("measurement.max_bundles_per_iteration", 100);
        zzc = r0.zzd("measurement.config.cache_time", 86400000);
        zzd = r0.zze("measurement.log_tag", "FA");
        zze = r0.zze("measurement.config.url_authority", "app-measurement.com");
        zzf = r0.zze("measurement.config.url_scheme", "https");
        zzg = r0.zzd("measurement.upload.debug_upload_interval", 1000);
        zzh = r0.zzd("measurement.lifetimevalue.max_currency_tracked", 4);
        zzi = r0.zzd("measurement.store.max_stored_events_per_app", 100000);
        zzj = r0.zzd("measurement.experiment.max_ids", 50);
        zzk = r0.zzd("measurement.audience.filter_result_max_count", 200);
        zzl = r0.zzd("measurement.alarm_manager.minimum_interval", 60000);
        zzm = r0.zzd("measurement.upload.minimum_delay", 500);
        zzn = r0.zzd("measurement.monitoring.sample_period_millis", 86400000);
        zzo = r0.zzd("measurement.upload.realtime_upload_interval", 10000);
        zzp = r0.zzd("measurement.upload.refresh_blacklisted_config_interval", 604800000);
        zzq = r0.zzd("measurement.config.cache_time.service", 3600000);
        zzr = r0.zzd("measurement.service_client.idle_disconnect_millis", 5000);
        zzs = r0.zze("measurement.log_tag.service", "FA-SVC");
        zzt = r0.zzd("measurement.upload.stale_data_deletion_interval", 86400000);
        zzu = r0.zzd("measurement.sdk.attribution.cache.ttl", 604800000);
        zzv = r0.zzd("measurement.redaction.app_instance_id.ttl", 7200000);
        zzw = r0.zzd("measurement.upload.backoff_period", 43200000);
        zzx = r0.zzd("measurement.upload.initial_upload_delay_time", 15000);
        zzy = r0.zzd("measurement.upload.interval", 3600000);
        zzz = r0.zzd("measurement.upload.max_bundle_size", 65536);
        zzA = r0.zzd("measurement.upload.max_bundles", 100);
        zzB = r0.zzd("measurement.upload.max_conversions_per_day", 500);
        zzC = r0.zzd("measurement.upload.max_error_events_per_day", 1000);
        zzD = r0.zzd("measurement.upload.max_events_per_bundle", 1000);
        zzE = r0.zzd("measurement.upload.max_events_per_day", 100000);
        zzF = r0.zzd("measurement.upload.max_public_events_per_day", 50000);
        zzG = r0.zzd("measurement.upload.max_queue_time", 2419200000L);
        zzH = r0.zzd("measurement.upload.max_realtime_events_per_day", 10);
        zzI = r0.zzd("measurement.upload.max_batch_size", 65536);
        zzJ = r0.zzd("measurement.upload.retry_count", 6);
        zzK = r0.zzd("measurement.upload.retry_time", 1800000);
        zzL = r0.zze("measurement.upload.url", "https://app-measurement.com/a");
        zzM = r0.zzd("measurement.upload.window_interval", 3600000);
    }

    public zzns() {
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzA() {
        return ((Long) zzF.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzB() {
        return ((Long) zzG.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzC() {
        return ((Long) zzH.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzD() {
        return ((Long) zzI.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzE() {
        return ((Long) zzJ.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzF() {
        return ((Long) zzK.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzG() {
        return ((Long) zzM.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final String zzH() {
        return (String) zze.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final String zzI() {
        return (String) zzf.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final String zzJ() {
        return (String) zzL.zzb();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zza() {
        return ((Long) zza.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzb() {
        return ((Long) zzb.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzc() {
        return ((Long) zzc.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzd() {
        return ((Long) zzg.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zze() {
        return ((Long) zzh.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzf() {
        return ((Long) zzi.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzg() {
        return ((Long) zzj.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzh() {
        return ((Long) zzk.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzi() {
        return ((Long) zzl.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzj() {
        return ((Long) zzm.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzk() {
        return ((Long) zzn.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzl() {
        return ((Long) zzo.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzm() {
        return ((Long) zzp.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzn() {
        return ((Long) zzr.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzo() {
        return ((Long) zzt.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzp() {
        return ((Long) zzu.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzq() {
        return ((Long) zzv.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzr() {
        return ((Long) zzw.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzs() {
        return ((Long) zzx.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzt() {
        return ((Long) zzy.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzu() {
        return ((Long) zzz.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzv() {
        return ((Long) zzA.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzw() {
        return ((Long) zzB.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzx() {
        return ((Long) zzC.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzy() {
        return ((Long) zzD.zzb()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.zznr
    public final long zzz() {
        return ((Long) zzE.zzb()).longValue();
    }
}
