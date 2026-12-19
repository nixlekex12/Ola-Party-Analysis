package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgwh extends zzhbo implements zzhdf {
    private static final zzgwh zza = null;
    private static volatile zzhdm zzb;
    private String zzc;
    private zzhac zzd;
    private int zze;

    static {
        zzgwh r0 = new zzgwh();
        zza = r0;
        zzhbo.zzca(zzgwh.class, r0);
    }

    private zzgwh() {
        this.zzc = "";
        this.zzd = zzhac.zzb;
    }

    public static zzgwe zza() {
        return (zzgwe) zza.zzaZ();
    }

    static /* synthetic */ zzgwh zzd() {
        return zza;
    }

    public static zzgwh zze() {
        return zza;
    }

    static /* synthetic */ void zzh(zzgwh r0, String r1) {
        r1.getClass();
        r0.zzc = r1;
    }

    static /* synthetic */ void zzi(zzgwh r0, zzhac r1) {
        r1.getClass();
        r0.zzd = r1;
    }

    static /* synthetic */ void zzj(zzgwh r0, zzgwg r1) {
        r0.zze = r1.zza();
    }

    public final zzgwg zzc() {
        zzgwg r0 = zzgwg.zzb(this.zze);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzgwg.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgwd r6 = null;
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
        monitor-enter(zzgwh.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgwh.class);     // Catch: Throwable -> L15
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
        return new zzgwe(r6);
    L24:
        return new zzgwh();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
    L29:
        return (byte) 1;
    }

    public final zzhac zzf() {
        return this.zzd;
    }

    public final String zzg() {
        return this.zzc;
    }
}
