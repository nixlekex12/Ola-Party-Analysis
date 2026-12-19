package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazz extends zzhbo implements zzhdf {
    private static final zzazz zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzbac zzd;
    private zzhac zze;
    private zzhac zzf;

    static {
        zzazz r0 = new zzazz();
        zza = r0;
        zzhbo.zzca(zzazz.class, r0);
    }

    private zzazz() {
        zzhac r0 = zzhac.zzb;
        this.zze = r0;
        this.zzf = r0;
    }

    static /* synthetic */ zzazz zza() {
        return zza;
    }

    public static zzazz zzc(zzhac r1, zzhay r2) throws zzhcd {
        return (zzazz) zzhbo.zzbr(zza, r1, r2);
    }

    public final zzbac zzd() {
        zzbac r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzbac.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzazx r6 = null;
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
        monitor-enter(zzazz.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzazz.class);     // Catch: Throwable -> L15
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
        return new zzazy(r6);
    L24:
        return new zzazz();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
    L29:
        return (byte) 1;
    }

    public final zzhac zze() {
        return this.zzf;
    }

    public final zzhac zzf() {
        return this.zze;
    }
}
