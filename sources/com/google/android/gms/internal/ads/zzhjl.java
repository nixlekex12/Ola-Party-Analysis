package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhjl extends zzhbo implements zzhdf {
    private static final zzhjl zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;
    private String zze;
    private zzhbw zzf;
    private int zzg;
    private zzhca zzh;
    private zzhac zzi;

    static {
        zzhjl r0 = new zzhjl();
        zza = r0;
        zzhbo.zzca(zzhjl.class, r0);
    }

    private zzhjl() {
        this.zze = "";
        this.zzf = zzhbo.zzbG();
        this.zzh = zzhbo.zzbK();
        this.zzi = zzhac.zzb;
    }

    static /* synthetic */ zzhjl zzc() {
        return zza;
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
        monitor-enter(zzhjl.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhjl.class);     // Catch: Throwable -> L15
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
        return new zzhjk(r6);
    L24:
        return new zzhjl();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u0016\u0005င\u0002\u0006\u001b\u0007ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", zzhjj.class, "zzi"});
    L29:
        return (byte) 1;
    }
}
