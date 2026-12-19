package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgvz extends zzhbo implements zzhdf {
    private static final zzgvz zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzgwc zzd;
    private int zze;
    private int zzf;

    static {
        zzgvz r0 = new zzgvz();
        zza = r0;
        zzhbo.zzca(zzgvz.class, r0);
    }

    private zzgvz() {
    }

    public static zzgvy zzd() {
        return (zzgvy) zza.zzaZ();
    }

    static /* synthetic */ zzgvz zze() {
        return zza;
    }

    public static zzgvz zzf() {
        return zza;
    }

    public static zzgvz zzg(zzhac r1, zzhay r2) throws zzhcd {
        return (zzgvz) zzhbo.zzbr(zza, r1, r2);
    }

    static /* synthetic */ void zzi(zzgvz r0, zzgwc r1) {
        r1.getClass();
        r0.zzd = r1;
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzj(zzgvz r0, int r1) {
        r0.zze = r1;
    }

    public final int zza() {
        return this.zze;
    }

    public final int zzc() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgvx r6 = null;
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
        monitor-enter(zzgvz.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgvz.class);     // Catch: Throwable -> L15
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
        return new zzgvy(r6);
    L24:
        return new zzgvz();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b\u0003\u000b", new Object[]{"zzc", "zzd", "zze", "zzf"});
    L29:
        return (byte) 1;
    }

    public final zzgwc zzh() {
        zzgwc r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgwc.zzf();
    }
}
