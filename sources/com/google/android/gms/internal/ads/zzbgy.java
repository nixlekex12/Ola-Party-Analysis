package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgy {
    public static final zzbfv zza = null;
    public static final zzbfv zzb = null;
    public static final zzbfv zzc = null;
    public static final zzbfv zzd = null;

    static {
        zza = zzbfv.zzd("gads:invalidate_token_at_refresh_start", true);
        zzb = zzbfv.zzd("gms:expose_token_for_gma:enabled", true);
        zzc = zzbfv.zzb("gads:timeout_for_trustless_token:millis", 2000);
        zzd = zzbfv.zzb("gads:cached_token:ttl_millis", 10800000);
    }
}
