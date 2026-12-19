package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhgj extends zzhbo implements zzhdf {
    private static final zzhbx zza = null;
    private static final zzhbx zzb = null;
    private static final zzhgj zzc = null;
    private static volatile zzhdm zzd;
    private boolean zzA;
    private zzhbw zzB;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh;
    private zzhca zzi;
    private int zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private String zzn;
    private int zzo;
    private int zzp;
    private int zzu;
    private boolean zzv;
    private zzhca zzw;
    private boolean zzx;
    private long zzy;
    private zzhbw zzz;

    static {
        zza = new zzhfs();
        zzb = new zzhft();
        zzhgj r0 = new zzhgj();
        zzc = r0;
        zzhbo.zzca(zzhgj.class, r0);
    }

    private zzhgj() {
        this.zzh = "";
        this.zzi = zzhbo.zzbK();
        this.zzn = "";
        this.zzw = zzhbo.zzbK();
        this.zzz = zzhbo.zzbG();
        this.zzB = zzhbo.zzbG();
    }

    static /* synthetic */ zzhgj zzc() {
        return zzc;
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
        zzhdm r7 = zzd;
        if (r7 == null) goto L9;
    L18:
        return r7;
    L9:
        monitor-enter(zzhgj.class);
        r7 = zzd;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zzc);     // Catch: Throwable -> L15
        zzd = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhgj.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zzc;
    L22:
        return new zzhfu(r6);
    L24:
        return new zzhgj();
    L26:
        return zzhbo.zzbR(zzc, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0004\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005᠌\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006\tဈ\u0007\nင\b\u000bင\t\fင\n\rဇ\u000b\u000e\u001b\u000fဇ\f\u0010ဂ\r\u0011ࠬ\u0012ဇ\u000e\u0013ࠬ", new Object[]{"zze", "zzf", zzhgh.zza, "zzg", "zzh", "zzi", "zzj", zzhgb.zza, "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", zzhfz.class, "zzx", "zzy", "zzz", zzhfl.zzb(), "zzA", "zzB", zzhge.zza});
    L29:
        return (byte) 1;
    }
}
