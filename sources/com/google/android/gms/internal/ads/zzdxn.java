package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzdxn extends Enum {
    public static final zzdxn zza = null;
    public static final zzdxn zzb = null;
    public static final zzdxn zzc = null;
    private static final /* synthetic */ zzdxn[] zzd = null;

    static {
        zzdxn r0 = new zzdxn("AD_REQUESTED", 0);
        zza = r0;
        zzdxn r1 = new zzdxn("AD_LOADED", 1);
        zzb = r1;
        zzdxn r3 = new zzdxn("AD_LOAD_FAILED", 2);
        zzc = r3;
        zzd = new zzdxn[]{r0, r1, r3};
    }

    private zzdxn(String r1, int r2) {
        super(r1, r2);
    }

    public static zzdxn[] values() {
        return (zzdxn[]) zzd.clone();
    }
}
