package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgvl extends zzhbo implements zzhdf {
    private static final zzgvl zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private int zzd;

    static {
        zzgvl r0 = new zzgvl();
        zza = r0;
        zzhbo.zzca(zzgvl.class, r0);
    }

    private zzgvl() {
    }

    public static zzgvk zzd() {
        return (zzgvk) zza.zzaZ();
    }

    static /* synthetic */ zzgvl zze() {
        return zza;
    }

    public static zzgvl zzf(zzhac r1, zzhay r2) throws zzhcd {
        return (zzgvl) zzhbo.zzbr(zza, r1, r2);
    }

    static /* synthetic */ void zzg(zzgvl r0, int r1) {
        r0.zzc = r1;
    }

    public final int zza() {
        return this.zzc;
    }

    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgvj r6 = null;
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
        monitor-enter(zzgvl.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgvl.class);     // Catch: Throwable -> L15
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
        return new zzgvk(r6);
    L24:
        return new zzgvl();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzd", "zzc"});
    L29:
        return (byte) 1;
    }
}
