package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgc {
    public static final zzbfv zza = null;
    public static final zzbfv zzb = null;
    public static final zzbfv zzc = null;
    public static final zzbfv zzd = null;
    public static final zzbfv zze = null;
    public static final zzbfv zzf = null;
    public static final zzbfv zzg = null;
    public static final zzbfv zzh = null;
    public static final zzbfv zzi = null;
    public static final zzbfv zzj = null;

    static {
        zza = zzbfv.zzd("gads:always_enable_crash_loop_counter:enabled", false);
        zzb = zzbfv.zzd("gads:crash_loop_stats_signal:enabled", false);
        zzc = zzbfv.zzd("gads:crash_without_flag_write_count:enabled", false);
        zzd = zzbfv.zzb("gads:crash_without_write_reset:count", -1);
        zze = zzbfv.zzd("gads:init_without_flag_write_count:enabled", false);
        zzf = zzbfv.zzb("gads:init_without_write_reset:count", -1);
        zzg = zzbfv.zzd("gads:reset_app_settings:enabled", false);
        zzh = zzbfv.zzd("gads:reset_counts_on_failure_service:enabled", false);
        zzi = zzbfv.zzd("gads:reset_counts_on_local_flag_save:enabled", false);
        zzj = zzbfv.zzd("gads:reset_counts_on_successful_service:enabled", false);
    }
}
