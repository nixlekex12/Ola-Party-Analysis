package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhir extends zzhbo implements zzhdf {
    private static final zzhir zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;
    private String zze;
    private zzhhh zzf;
    private zzhhl zzg;
    private int zzh;
    private zzhbw zzi;
    private String zzj;
    private int zzk;
    private zzhca zzl;
    private byte zzm;

    static {
        zzhir r0 = new zzhir();
        zza = r0;
        zzhbo.zzca(zzhir.class, r0);
    }

    private zzhir() {
        this.zzm = 2;
        this.zze = "";
        this.zzi = zzhbo.zzbG();
        this.zzj = "";
        this.zzl = zzhbo.zzbK();
    }

    public static zzhiq zze() {
        return (zzhiq) zza.zzaZ();
    }

    static /* synthetic */ zzhir zzf() {
        return zza;
    }

    static /* synthetic */ void zzh(zzhir r1, int r2) {
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zzi(zzhir r1, String r2) {
        r2.getClass();
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zzj(zzhir r0, zzhhh r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zzc |= 4;
    }

    static /* synthetic */ void zzk(zzhir r0, zzhip r1) {
        r0.zzk = r1.zza();
        r0.zzc |= 64;
    }

    static /* synthetic */ void zzl(zzhir r2, String r3) {
        r3.getClass();
        zzhca r0 = r2.zzl;
        if (r0.zzc() == true) goto L5;
        r2.zzl = zzhbo.zzbL(r0);
    L5:
        r2.zzl.add(r3);
    }

    public final int zzc() {
        return this.zzl.size();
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
        monitor-enter(zzhir.class);
        r8 = zzb;     // Catch: Throwable -> L15
        if (r8 != null) goto L13;
        r8 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r8;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhir.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        if (r4 != null) goto L29;
        r0 = 0;
    L29:
        this.zzm = r0;
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzhiq(r7);
    L24:
        return new zzhir();
    L26:
        return zzhbo.zzbR(zza, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0003\u0001ᔄ\u0000\u0002ဈ\u0001\u0003ᐉ\u0002\u0004ᐉ\u0003\u0005င\u0004\u0006\u0016\u0007ဈ\u0005\b᠌\u0006\t\u001a", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzhio.zza, "zzl"});
    L32:
        return Byte.valueOf(this.zzm);
    }

    public final String zzg() {
        return this.zze;
    }
}
