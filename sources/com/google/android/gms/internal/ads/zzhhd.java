package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhhd extends zzhbo implements zzhdf {
    private static final zzhhd zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzhac zzd;
    private zzhac zze;
    private byte zzf;

    static {
        zzhhd r0 = new zzhhd();
        zza = r0;
        zzhbo.zzca(zzhhd.class, r0);
    }

    private zzhhd() {
        this.zzf = 2;
        zzhac r0 = zzhac.zzb;
        this.zzd = r0;
        this.zze = r0;
    }

    public static zzhhc zzc() {
        return (zzhhc) zza.zzaZ();
    }

    static /* synthetic */ zzhhd zze() {
        return zza;
    }

    static /* synthetic */ void zzf(zzhhd r1, zzhac r2) {
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zzg(zzhhd r1, zzhac r2) {
        r1.zzc |= 2;
        r1.zze = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r3, Object r4, Object r5) {
        zzhbn r6 = zzhbn.zza;
        zzhfr r7 = null;
        byte r0 = 1;
        switch(r3.ordinal()) {
            case 0: goto L32;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        zzhdm r8 = zzb;
        if (r8 == null) goto L9;
    L18:
        return r8;
    L9:
        monitor-enter(zzhhd.class);
        r8 = zzb;     // Catch: Throwable -> L15
        if (r8 != null) goto L13;
        r8 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r8;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhhd.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        if (r4 != null) goto L29;
        r0 = 0;
    L29:
        this.zzf = r0;
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzhhc(r7);
    L24:
        return new zzhhd();
    L26:
        return zzhbo.zzbR(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ᔊ\u0000\u0002ည\u0001", new Object[]{"zzc", "zzd", "zze"});
    L32:
        return Byte.valueOf(this.zzf);
    }
}
