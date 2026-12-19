package com.google.android.gms.internal.ads;

import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzatd extends zzhbo implements zzhdf {
    private static final zzatd zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private String zzd;
    private long zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private String zzk;
    private long zzl;
    private String zzm;
    private String zzn;
    private zzhca zzo;
    private int zzp;

    static {
        zzatd r0 = new zzatd();
        zza = r0;
        zzhbo.zzca(zzatd.class, r0);
    }

    private zzatd() {
        this.zzd = "";
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzk = "";
        this.zzm = "";
        this.zzn = "";
        this.zzo = zzhbo.zzbK();
    }

    public static zzasx zza() {
        return (zzasx) zza.zzaZ();
    }

    static /* synthetic */ zzatd zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzatd r1, long r2) {
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zze(zzatd r1, String r2) {
        r2.getClass();
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzf(zzatd r1, String r2) {
        r2.getClass();
        r1.zzc |= 8;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzg(zzatd r1, String r2) {
        r1.zzc |= 16;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzh(zzatd r1, String r2) {
        r1.zzc |= Segment.SHARE_MINIMUM;
        r1.zzn = r2;
    }

    static /* synthetic */ void zzi(zzatd r0, zzatc r1) {
        r0.zzp = r1.zza();
        r0.zzc |= 2048;
    }

    static /* synthetic */ void zzj(zzatd r1, String r2) {
        r2.getClass();
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzasw r6 = null;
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
        monitor-enter(zzatd.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzatd.class);     // Catch: Throwable -> L15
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
        return new zzasx(r6);
    L24:
        return new zzatd();
    L26:
        return zzhbo.zzbR(zza, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", zzasz.class, "zzp", zzatb.zza});
    L29:
        return (byte) 1;
    }
}
