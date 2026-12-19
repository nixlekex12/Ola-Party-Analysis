package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhjv extends zzhbo implements zzhdf {
    private static final zzhjv zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private String zzd;
    private String zze;
    private int zzf;
    private zzhca zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private double zzk;
    private zzhca zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzp;
    private boolean zzu;

    static {
        zzhjv r0 = new zzhjv();
        zza = r0;
        zzhbo.zzca(zzhjv.class, r0);
    }

    private zzhjv() {
        this.zzd = "";
        this.zze = "";
        this.zzf = 4;
        this.zzg = zzhbo.zzbK();
        this.zzh = "";
        this.zzi = "";
        this.zzl = zzhbo.zzbK();
    }

    static /* synthetic */ zzhjv zzc() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzhfr r6 = null;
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
        monitor-enter(zzhjv.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhjv.class);     // Catch: Throwable -> L15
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
        return new zzhjm(r6);
    L24:
        return new zzhjv();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0002\u0000\u0001ဈ\u0000\u0002᠌\u0002\u0003\u001a\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007က\u0006\b\u001b\tဈ\u0001\n᠌\u0007\u000bဇ\b\fဇ\t\rဇ\n\u000eဇ\u000b", new Object[]{"zzc", "zzd", "zzf", zzhjt.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", zzhjr.class, "zze", "zzm", zzhjo.zza, "zzn", "zzo", "zzp", "zzu"});
    L29:
        return (byte) 1;
    }
}
