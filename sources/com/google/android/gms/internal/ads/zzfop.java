package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfop extends Enum {
    public static final zzfop zza = null;
    public static final zzfop zzb = null;
    public static final zzfop zzc = null;
    private static final /* synthetic */ zzfop[] zzd = null;
    private final String zze;

    static {
        zzfop r0 = new zzfop("CTV", 0, "ctv");
        zza = r0;
        zzfop r1 = new zzfop("MOBILE", 1, "mobile");
        zzb = r1;
        zzfop r3 = new zzfop("OTHER", 2, "other");
        zzc = r3;
        zzd = new zzfop[]{r0, r1, r3};
    }

    private zzfop(String r1, int r2, String r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzfop[] values() {
        return (zzfop[]) zzd.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}
