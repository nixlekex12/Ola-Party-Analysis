package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfsb extends Enum implements zzhbs {
    public static final zzfsb zza = null;
    public static final zzfsb zzb = null;
    private static final zzhbt zzc = null;
    private static final /* synthetic */ zzfsb[] zzd = null;
    private final int zze;

    static {
        zzfsb r0 = new zzfsb("BLOCKED_REASON_UNKNOWN", 0, 1);
        zza = r0;
        zzfsb r1 = new zzfsb("BLOCKED_REASON_BACKGROUND", 1, 2);
        zzb = r1;
        zzd = new zzfsb[]{r0, r1};
        zzc = new zzfrz();
    }

    private zzfsb(String r1, int r2, int r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzfsb[] values() {
        return (zzfsb[]) zzd.clone();
    }

    public static zzfsb zzb(int r1) {
        if (r1 == 1) goto L11;
        if (r1 == 2) goto L9;
        return null;
    L9:
        return zzb;
    L11:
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
