package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbac extends zzhbo implements zzhdf {
    private static final zzbac zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private long zzf;
    private long zzg;
    private long zzh;

    static {
        zzbac r0 = new zzbac();
        zza = r0;
        zzhbo.zzca(zzbac.class, r0);
    }

    private zzbac() {
        this.zzd = "";
        this.zze = "";
    }

    public static zzbab zze() {
        return (zzbab) zza.zzaZ();
    }

    static /* synthetic */ zzbac zzf() {
        return zza;
    }

    public static zzbac zzg() {
        return zza;
    }

    public static zzbac zzh(zzhac r1) throws zzhcd {
        return (zzbac) zzhbo.zzbm(zza, r1);
    }

    public static zzbac zzi(zzhac r1, zzhay r2) throws zzhcd {
        return (zzbac) zzhbo.zzbr(zza, r1, r2);
    }

    static /* synthetic */ void zzl(zzbac r1, String r2) {
        r2.getClass();
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zzm(zzbac r1, long r2) {
        r1.zzc |= 16;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzn(zzbac r1, String r2) {
        r2.getClass();
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zzo(zzbac r1, long r2) {
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzp(zzbac r1, long r2) {
        r1.zzc |= 8;
        r1.zzg = r2;
    }

    public final long zza() {
        return this.zzg;
    }

    public final long zzc() {
        return this.zzf;
    }

    public final long zzd() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzbaa r6 = null;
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
        monitor-enter(zzbac.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzbac.class);     // Catch: Throwable -> L15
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
        return new zzbab(r6);
    L24:
        return new zzbac();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဃ\u0002\u0004ဃ\u0003\u0005ဃ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
    L29:
        return (byte) 1;
    }

    public final String zzj() {
        return this.zze;
    }

    public final String zzk() {
        return this.zzd;
    }
}
