package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsd extends zzhbo implements zzhdf {
    private static final zzhbx zza = null;
    private static final zzfsd zzb = null;
    private static volatile zzhdm zzc;
    private int zzd;
    private zzhbw zze;
    private String zzf;
    private String zzg;
    private String zzh;

    static {
        zza = new zzfry();
        zzfsd r0 = new zzfsd();
        zzb = r0;
        zzhbo.zzca(zzfsd.class, r0);
    }

    private zzfsd() {
        this.zze = zzhbo.zzbG();
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
    }

    public static zzfsc zza() {
        return (zzfsc) zzb.zzaZ();
    }

    static /* synthetic */ zzfsd zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzfsd r2, zzfsb r3) {
        r3.getClass();
        zzhbw r0 = r2.zze;
        if (r0.zzc() == true) goto L5;
        r2.zze = zzhbo.zzbH(r0);
    L5:
        r2.zze.zzi(r3.zza());
    }

    static /* synthetic */ void zze(zzfsd r1, String r2) {
        r2.getClass();
        r1.zzd |= 1;
        r1.zzf = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzfry r6 = null;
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
        zzhdm r7 = zzc;
        if (r7 == null) goto L9;
    L18:
        return r7;
    L9:
        monitor-enter(zzfsd.class);
        r7 = zzc;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zzb);     // Catch: Throwable -> L15
        zzc = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzfsd.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zzb;
    L22:
        return new zzfsc(r6);
    L24:
        return new zzfsd();
    L26:
        return zzhbo.zzbR(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ࠞ\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002", new Object[]{"zzd", "zze", zzfsa.zza, "zzf", "zzg", "zzh"});
    L29:
        return (byte) 1;
    }
}
