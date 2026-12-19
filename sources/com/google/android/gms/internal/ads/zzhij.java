package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhij extends zzhbo implements zzhdf {
    private static final zzhij zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;
    private String zze;
    private zzhac zzf;
    private zzhac zzg;

    static {
        zzhij r0 = new zzhij();
        zza = r0;
        zzhbo.zzca(zzhij.class, r0);
    }

    private zzhij() {
        this.zze = "";
        zzhac r0 = zzhac.zzb;
        this.zzf = r0;
        this.zzg = r0;
    }

    public static zzhif zzc() {
        return (zzhif) zza.zzaZ();
    }

    static /* synthetic */ zzhij zze() {
        return zza;
    }

    static /* synthetic */ void zzf(zzhij r0, zzhii r1) {
        r0.zzd = r1.zza();
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzg(zzhij r0, String r1) {
        r0.zzc |= 2;
        r0.zze = "image/png";
    }

    static /* synthetic */ void zzh(zzhij r1, zzhac r2) {
        r2.getClass();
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
        monitor-enter(zzhij.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhij.class);     // Catch: Throwable -> L15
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
        return new zzhif(r6);
    L24:
        return new zzhij();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", zzhih.zza, "zze", "zzf", "zzg"});
    L29:
        return (byte) 1;
    }
}
