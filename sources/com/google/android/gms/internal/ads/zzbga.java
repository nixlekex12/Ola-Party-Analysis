package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbga {
    public static final zzbfv zza = null;
    public static final zzbfv zzb = null;
    public static final zzbfv zzc = null;
    public static final zzbfv zzd = null;
    public static final zzbfv zze = null;

    static {
        zza = zzbfw.zzf("gads:consent:gmscore:dsid:enabled", true);
        zzb = zzbfw.zzf("gads:consent:gmscore:lat:enabled", true);
        zzc = new zzbfw("gads:consent:gmscore:backend_url", "https://adservice.google.com/getconfig/pubvendors", 4);
        zzd = new zzbfw("gads:consent:gmscore:time_out", 10000L, 2);
        zze = zzbfw.zzf("gads:consent:gmscore:enabled", true);
    }
}
