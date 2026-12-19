package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgwy extends zzhbo implements zzhdf {
    private static final zzgwy zza = null;
    private static volatile zzhdm zzb;
    private String zzc;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzgwy r0 = new zzgwy();
        zza = r0;
        zzhbo.zzca(zzgwy.class, r0);
    }

    private zzgwy() {
        this.zzc = "";
    }

    public static zzgwx zza() {
        return (zzgwx) zza.zzaZ();
    }

    static /* synthetic */ zzgwy zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzgwy r0, String r1) {
        r1.getClass();
        r0.zzc = r1;
    }

    static /* synthetic */ void zze(zzgwy r0, zzgxn r1) {
        r0.zzf = r1.zza();
    }

    static /* synthetic */ void zzf(zzgwy r0, zzgwj r1) {
        r0.zzd = r1.zza();
    }

    static /* synthetic */ void zzg(zzgwy r0, int r1) {
        r0.zze = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwv r6 = null;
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
        monitor-enter(zzgwy.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwy.class);     // Catch: Throwable -> L15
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
        return new zzgwx(r6);
    L24:
        return new zzgwy();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf"});
    L29:
        return (byte) 1;
    }
}
