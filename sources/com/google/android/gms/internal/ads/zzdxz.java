package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzdxz extends Enum {
    public static final zzdxz zza = null;
    public static final zzdxz zzb = null;
    public static final zzdxz zzc = null;
    public static final zzdxz zzd = null;
    private static final /* synthetic */ zzdxz[] zze = null;

    static {
        zzdxz r0 = new zzdxz(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        zza = r0;
        zzdxz r1 = new zzdxz("API", 1);
        zzb = r1;
        zzdxz r3 = new zzdxz("GESTURE", 2);
        zzc = r3;
        zzdxz r5 = new zzdxz("DEBUG_MENU", 3);
        zzd = r5;
        zze = new zzdxz[]{r0, r1, r3, r5};
    }

    private zzdxz(String r1, int r2) {
        super(r1, r2);
    }

    public static zzdxz[] values() {
        return (zzdxz[]) zze.clone();
    }
}
