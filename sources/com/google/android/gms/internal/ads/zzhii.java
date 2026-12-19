package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhii extends Enum implements zzhbs {
    public static final zzhii zza = null;
    public static final zzhii zzb = null;
    private static final zzhbt zzc = null;
    private static final /* synthetic */ zzhii[] zzd = null;
    private final int zze;

    static {
        zzhii r0 = new zzhii("TYPE_UNKNOWN", 0, 0);
        zza = r0;
        zzhii r1 = new zzhii("TYPE_CREATIVE", 1, 1);
        zzb = r1;
        zzd = new zzhii[]{r0, r1};
        zzc = new zzhig();
    }

    private zzhii(String r1, int r2, int r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzhii[] values() {
        return (zzhii[]) zzd.clone();
    }

    public static zzhii zzb(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return null;
    L8:
        return zzb;
    L10:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zze;
    }
}
