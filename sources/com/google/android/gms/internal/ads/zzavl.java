package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzavl extends zzhbo implements zzhdf {
    private static final zzavl zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzhca zzd;
    private zzhac zze;
    private int zzf;
    private int zzg;

    static {
        zzavl r0 = new zzavl();
        zza = r0;
        zzhbo.zzca(zzavl.class, r0);
    }

    private zzavl() {
        this.zzd = zzhbo.zzbK();
        this.zze = zzhac.zzb;
        this.zzf = 1;
        this.zzg = 1;
    }

    public static zzavk zza() {
        return (zzavk) zza.zzaZ();
    }

    static /* synthetic */ zzavl zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzavl r2, zzhac r3) {
        zzhca r0 = r2.zzd;
        if (r0.zzc() == true) goto L5;
        r2.zzd = zzhbo.zzbL(r0);
    L5:
        r2.zzd.add(r3);
    }

    static /* synthetic */ void zze(zzavl r1, zzhac r2) {
        r1.zzc |= 1;
        r1.zze = r2;
    }

    static /* synthetic */ void zzf(zzavl r0, zzauz r1) {
        r0.zzg = r1.zza();
        r0.zzc |= 4;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzato r6 = null;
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
        monitor-enter(zzavl.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzavl.class);     // Catch: Throwable -> L15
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
        return new zzavk(r6);
    L24:
        return new zzavl();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", zzave.zza, "zzg", zzauy.zza});
    L29:
        return (byte) 1;
    }
}
