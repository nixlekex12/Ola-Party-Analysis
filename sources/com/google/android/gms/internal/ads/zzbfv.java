package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public class zzbfv {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    protected zzbfv(String r1, Object r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public static zzbfv zza(String r1, double r2) {
        return new zzbfv(r1, Double.valueOf(r2), 3);
    }

    public static zzbfv zzb(String r1, long r2) {
        return new zzbfv(r1, Long.valueOf(r2), 2);
    }

    public static zzbfv zzc(String r2, String r3) {
        return new zzbfv(r2, r3, 4);
    }

    public static zzbfv zzd(String r2, boolean r3) {
        return new zzbfv(r2, Boolean.valueOf(r3), 1);
    }

    public final Object zze() {
        zzbgz r0 = zzbhb.zza();
        if (r0 == null) goto L5;
        int r1 = this.zzc - 1;
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        return r0.zzd(this.zza, (String) this.zzb);
    L18:
        return r0.zzb(this.zza, ((Double) this.zzb).doubleValue());
    L20:
        return r0.zzc(this.zza, ((Long) this.zzb).longValue());
    L22:
        return r0.zza(this.zza, ((Boolean) this.zzb).booleanValue());
    L5:
        if (zzbhb.zzb() == null) goto L8;
        zzbhb.zzb().zza();
    L8:
        return this.zzb;
    }
}
