package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhit extends zzhbo implements zzhdf {
    private static final zzhit zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private String zzd;
    private long zze;
    private boolean zzf;
    private int zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;

    static {
        zzhit r0 = new zzhit();
        zza = r0;
        zzhbo.zzca(zzhit.class, r0);
    }

    private zzhit() {
        this.zzd = "";
        this.zzh = "";
        this.zzi = "";
    }

    public static zzhis zzc() {
        return (zzhis) zza.zzaZ();
    }

    static /* synthetic */ zzhit zze() {
        return zza;
    }

    static /* synthetic */ void zzf(zzhit r1, String r2) {
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zzg(zzhit r1, long r2) {
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zzh(zzhit r1, boolean r2) {
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzhfr r6 = null;
        switch(r2.ordinal()) {
            case 0: goto L29;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        zzhdm r7 = zzb;
        if (r7 == null) goto L9;
    L18:
        return r7;
    L9:
        monitor-enter(zzhit.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhit.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzhis(r6);
    L24:
        return new zzhit();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဇ\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", zzhiv.zza, "zzh", "zzi", "zzj"});
    L29:
        return (byte) 1;
    }
}
