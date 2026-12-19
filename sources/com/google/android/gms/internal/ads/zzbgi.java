package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgi {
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
    public static final zzbfv zzk = null;
    public static final zzbfv zzl = null;

    static {
        zza = zzbfv.zzd("gads:init:init_on_bg_thread", true);
        zzb = zzbfv.zzd("gads:init:init_on_single_bg_thread", false);
        zzc = zzbfv.zzd("gads:adloader_load_bg_thread", true);
        zzd = zzbfv.zzd("gads:appopen_load_on_bg_thread", true);
        zze = zzbfv.zzd("gads:banner_destroy_bg_thread", false);
        zzf = zzbfv.zzd("gads:banner_load_bg_thread", true);
        zzg = zzbfv.zzd("gads:banner_pause_bg_thread", false);
        zzh = zzbfv.zzd("gads:banner_resume_bg_thread", false);
        zzi = zzbfv.zzd("gads:interstitial_load_on_bg_thread", true);
        zzj = zzbfv.zzd("gads:persist_flags_on_bg_thread", true);
        zzk = zzbfv.zzd("gads:query_info_bg_thread", true);
        zzl = zzbfv.zzd("gads:rewarded_load_bg_thread", true);
    }
}
