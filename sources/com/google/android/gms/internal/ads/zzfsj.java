package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfsj extends zzhbo implements zzhdf {
    private static final zzfsj zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;
    private String zze;
    private String zzf;
    private zzfsd zzg;

    static {
        zzfsj r0 = new zzfsj();
        zza = r0;
        zzhbo.zzca(zzfsj.class, r0);
    }

    private zzfsj() {
        this.zze = "";
        this.zzf = "";
    }

    public static zzfsf zza() {
        return (zzfsf) zza.zzaZ();
    }

    static /* synthetic */ zzfsj zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzfsj r0, zzfsi r1) {
        r0.zzd = r1.zza();
        r0.zzc |= 1;
    }

    static /* synthetic */ void zze(zzfsj r1, String r2) {
        r2.getClass();
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zzf(zzfsj r0, zzfsd r1) {
        r1.getClass();
        r0.zzg = r1;
        r0.zzc |= 8;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzfse r6 = null;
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
        monitor-enter(zzfsj.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzfsj.class);     // Catch: Throwable -> L15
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
        return new zzfsf(r6);
    L24:
        return new zzfsj();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003", new Object[]{"zzc", "zzd", zzfsh.zza, "zze", "zzf", "zzg"});
    L29:
        return (byte) 1;
    }
}
