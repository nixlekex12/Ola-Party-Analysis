package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgr {
    public static final zzbfv zza = null;
    public static final zzbfv zzb = null;
    public static final zzbfv zzc = null;
    public static final zzbfv zzd = null;

    static {
        zza = zzbfv.zzd("gads:separate_url_generation:enabled", true);
        zzb = zzbfv.zzc("gads:google_ad_request_domains", "googleads.g.doubleclick.net;pubads.g.doubleclick.net");
        zzc = zzbfv.zzb("gads:url_cache:max_size", 200);
        zzd = zzbfv.zzd("gads:use_request_id_as_url_cache_key:enabled", true);
    }
}
