package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfsi extends Enum implements zzhbs {
    public static final zzfsi zza = null;
    public static final zzfsi zzb = null;
    private static final zzhbt zzc = null;
    private static final /* synthetic */ zzfsi[] zzd = null;
    private final int zze;

    static {
        zzfsi r0 = new zzfsi("EVENT_TYPE_UNKNOWN", 0, 0);
        zza = r0;
        zzfsi r1 = new zzfsi("BLOCKED_IMPRESSION", 1, 1);
        zzb = r1;
        zzd = new zzfsi[]{r0, r1};
        zzc = new zzfsg();
    }

    private zzfsi(String r1, int r2, int r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzfsi[] values() {
        return (zzfsi[]) zzd.clone();
    }

    public static zzfsi zzb(int r1) {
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
