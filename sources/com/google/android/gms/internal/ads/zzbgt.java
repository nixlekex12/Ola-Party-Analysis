package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgt {
    public static final zzbfv zza = null;
    public static final zzbfv zzb = null;
    public static final zzbfv zzc = null;
    public static final zzbfv zzd = null;
    public static final zzbfv zze = null;
    public static final zzbfv zzf = null;
    public static final zzbfv zzg = null;

    static {
        zza = zzbfv.zzb("gads:dynamite_load:fail:sample_rate", 10000);
        zzb = zzbfv.zzd("gads:report_dynamite_crash_in_background_thread", false);
        zzc = zzbfv.zzc("gads:public_beta:traffic_multiplier", "1.0");
        zzd = zzbfv.zzc("gads:sdk_crash_report_class_prefix", "com.google.");
        zze = zzbfv.zzd("gads:sdk_crash_report_enabled", false);
        zzf = zzbfv.zzd("gads:sdk_crash_report_full_stacktrace", false);
        zzg = zzbfv.zza("gads:trapped_exception_sample_rate", 0.01d);
    }
}
