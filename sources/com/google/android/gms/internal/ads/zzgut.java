package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgut extends zzhbo implements zzhdf {
    private static final zzgut zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;
    private zzguz zze;
    private zzhac zzf;

    static {
        zzgut r0 = new zzgut();
        zza = r0;
        zzhbo.zzca(zzgut.class, r0);
    }

    private zzgut() {
        this.zzf = zzhac.zzb;
    }

    public static zzgus zzc() {
        return (zzgus) zza.zzaZ();
    }

    static /* synthetic */ zzgut zzd() {
        return zza;
    }

    public static zzgut zze(zzhac r1, zzhay r2) throws zzhcd {
        return (zzgut) zzhbo.zzbr(zza, r1, r2);
    }

    public static zzhdm zzh() {
        return zza.zzbM();
    }

    static /* synthetic */ void zzi(zzgut r0, zzguz r1) {
        r1.getClass();
        r0.zze = r1;
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzj(zzgut r0, zzhac r1) {
        r0.zzf = r1;
    }

    public final int zza() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgur r6 = null;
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
        monitor-enter(zzgut.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgut.class);     // Catch: Throwable -> L15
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
        return new zzgus(r6);
    L24:
        return new zzgut();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002ဉ\u0000\u0003\n", new Object[]{"zzc", "zzd", "zze", "zzf"});
    L29:
        return (byte) 1;
    }

    public final zzguz zzf() {
        zzguz r0 = this.zze;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzguz.zze();
    }

    public final zzhac zzg() {
        return this.zzf;
    }
}
