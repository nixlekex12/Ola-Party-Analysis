package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzdxw extends Enum {
    public static final zzdxw zza = null;
    public static final zzdxw zzb = null;
    public static final zzdxw zzc = null;
    private static final /* synthetic */ zzdxw[] zzd = null;

    static {
        zzdxw r0 = new zzdxw("NONE", 0);
        zza = r0;
        zzdxw r1 = new zzdxw("SHAKE", 1);
        zzb = r1;
        zzdxw r3 = new zzdxw("FLICK", 2);
        zzc = r3;
        zzd = new zzdxw[]{r0, r1, r3};
    }

    private zzdxw(String r1, int r2) {
        super(r1, r2);
    }

    public static zzdxw[] values() {
        return (zzdxw[]) zzd.clone();
    }
}
