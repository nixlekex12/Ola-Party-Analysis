package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhhh extends zzhbo implements zzhdf {
    private static final zzhhh zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzhhg zzd;
    private zzhca zze;
    private zzhac zzf;
    private zzhac zzg;
    private int zzh;
    private byte zzi;

    static {
        zzhhh r0 = new zzhhh();
        zza = r0;
        zzhbo.zzca(zzhhh.class, r0);
    }

    private zzhhh() {
        this.zzi = 2;
        this.zze = zzhbo.zzbK();
        zzhac r0 = zzhac.zzb;
        this.zzf = r0;
        this.zzg = r0;
    }

    public static zzhhe zzc() {
        return (zzhhe) zza.zzaZ();
    }

    static /* synthetic */ zzhhh zze() {
        return zza;
    }

    static /* synthetic */ void zzf(zzhhh r2, zzhhd r3) {
        r3.getClass();
        zzhca r0 = r2.zze;
        if (r0.zzc() == true) goto L5;
        r2.zze = zzhbo.zzbL(r0);
    L5:
        r2.zze.add(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r3, Object r4, Object r5) {
        zzhbn r6 = zzhbn.zza;
        zzhfr r7 = null;
        byte r0 = 1;
        switch(r3.ordinal()) {
            case 0: goto L32;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        zzhdm r8 = zzb;
        if (r8 == null) goto L9;
    L18:
        return r8;
    L9:
        monitor-enter(zzhhh.class);
        r8 = zzb;     // Catch: Throwable -> L15
        if (r8 != null) goto L13;
        r8 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r8;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhhh.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        if (r4 != null) goto L29;
        r0 = 0;
    L29:
        this.zzi = r0;
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzhhe(r7);
    L24:
        return new zzhhh();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0001\u0001ဉ\u0000\u0002Л\u0003ည\u0001\u0004ည\u0002\u0005င\u0003", new Object[]{"zzc", "zzd", "zze", zzhhd.class, "zzf", "zzg", "zzh"});
    L32:
        return Byte.valueOf(this.zzi);
    }
}
