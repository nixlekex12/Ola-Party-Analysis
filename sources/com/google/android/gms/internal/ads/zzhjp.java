package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhjp extends Enum implements zzhbs {
    public static final zzhjp zza = null;
    public static final zzhjp zzb = null;
    public static final zzhjp zzc = null;
    public static final zzhjp zzd = null;
    public static final zzhjp zze = null;
    public static final zzhjp zzf = null;
    private static final zzhbt zzg = null;
    private static final /* synthetic */ zzhjp[] zzh = null;
    private final int zzi;

    static {
        zzhjp r0 = new zzhjp("UNDEFINED", 0, 0);
        zza = r0;
        zzhjp r1 = new zzhjp("BROWSER_INITIATED", 1, 1);
        zzb = r1;
        zzhjp r3 = new zzhjp("RENDERER_INITIATED_WITHOUT_USER_GESTURE", 2, 2);
        zzc = r3;
        zzhjp r5 = new zzhjp("RENDERER_INITIATED_WITH_USER_GESTURE", 3, 3);
        zzd = r5;
        zzhjp r7 = new zzhjp("COPY_PASTE_USER_INITIATED", 4, 4);
        zze = r7;
        zzhjp r9 = new zzhjp("NOTIFICATION_INITIATED", 5, 5);
        zzf = r9;
        zzh = new zzhjp[]{r0, r1, r3, r5, r7, r9};
        zzg = new zzhjn();
    }

    private zzhjp(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzi = r3;
    }

    public static zzhjp[] values() {
        return (zzhjp[]) zzh.clone();
    }

    public static zzhjp zzb(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return null;
    L16:
        return zzf;
    L18:
        return zze;
    L20:
        return zzd;
    L22:
        return zzc;
    L24:
        return zzb;
    L26:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzi;
    }
}
