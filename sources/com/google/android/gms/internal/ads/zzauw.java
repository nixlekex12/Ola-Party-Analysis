package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzauw extends zzhbo implements zzhdf {
    private static final zzauw zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzhac zzd;
    private zzhac zze;
    private zzhac zzf;
    private zzhac zzg;

    static {
        zzauw r0 = new zzauw();
        zza = r0;
        zzhbo.zzca(zzauw.class, r0);
    }

    private zzauw() {
        zzhac r0 = zzhac.zzb;
        this.zzd = r0;
        this.zze = r0;
        this.zzf = r0;
        this.zzg = r0;
    }

    public static zzauv zza() {
        return (zzauv) zza.zzaZ();
    }

    static /* synthetic */ zzauw zzc() {
        return zza;
    }

    public static zzauw zzd(byte[] r1, zzhay r2) throws zzhcd {
        return (zzauw) zzhbo.zzbx(zza, r1, r2);
    }

    static /* synthetic */ void zzi(zzauw r1, zzhac r2) {
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zzj(zzauw r1, zzhac r2) {
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zzk(zzauw r1, zzhac r2) {
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzl(zzauw r1, zzhac r2) {
        r1.zzc |= 8;
        r1.zzg = r2;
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
        monitor-enter(zzauw.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzauw.class);     // Catch: Throwable -> L15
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
        return new zzauv(r6);
    L24:
        return new zzauw();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
    L29:
        return (byte) 1;
    }

    public final zzhac zze() {
        return this.zzd;
    }

    public final zzhac zzf() {
        return this.zze;
    }

    public final zzhac zzg() {
        return this.zzg;
    }

    public final zzhac zzh() {
        return this.zzf;
    }
}
