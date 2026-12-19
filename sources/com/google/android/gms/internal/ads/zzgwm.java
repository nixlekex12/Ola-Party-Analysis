package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgwm extends zzhbo implements zzhdf {
    private static final zzgwm zza = null;
    private static volatile zzhdm zzb;
    private String zzc;
    private zzhac zzd;
    private int zze;

    static {
        zzgwm r0 = new zzgwm();
        zza = r0;
        zzhbo.zzca(zzgwm.class, r0);
    }

    private zzgwm() {
        this.zzc = "";
        this.zzd = zzhac.zzb;
    }

    public static zzgwl zza() {
        return (zzgwl) zza.zzaZ();
    }

    public static zzgwl zzc(zzgwm r1) {
        return (zzgwl) zza.zzba(r1);
    }

    static /* synthetic */ zzgwm zzd() {
        return zza;
    }

    public static zzgwm zze() {
        return zza;
    }

    public static zzgwm zzf(byte[] r1, zzhay r2) throws zzhcd {
        return (zzgwm) zzhbo.zzbx(zza, r1, r2);
    }

    static /* synthetic */ void zzj(zzgwm r0, String r1) {
        r1.getClass();
        r0.zzc = r1;
    }

    static /* synthetic */ void zzk(zzgwm r0, zzhac r1) {
        r1.getClass();
        r0.zzd = r1;
    }

    static /* synthetic */ void zzl(zzgwm r0, zzgxn r1) {
        r0.zze = r1.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwk r6 = null;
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
        monitor-enter(zzgwm.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwm.class);     // Catch: Throwable -> L15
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
        return new zzgwl(r6);
    L24:
        return new zzgwm();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
    L29:
        return (byte) 1;
    }

    public final zzgxn zzg() {
        zzgxn r0 = zzgxn.zzb(this.zze);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgxn.zzf;
    }

    public final zzhac zzh() {
        return this.zzd;
    }

    public final String zzi() {
        return this.zzc;
    }
}
