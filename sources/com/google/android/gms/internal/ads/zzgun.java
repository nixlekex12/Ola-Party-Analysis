package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgun extends zzhbo implements zzhdf {
    private static final zzgun zza = null;
    private static volatile zzhdm zzb;
    private int zzc;
    private zzguq zzd;
    private int zze;

    static {
        zzgun r0 = new zzgun();
        zza = r0;
        zzhbo.zzca(zzgun.class, r0);
    }

    private zzgun() {
    }

    public static zzgum zzc() {
        return (zzgum) zza.zzaZ();
    }

    static /* synthetic */ zzgun zzd() {
        return zza;
    }

    public static zzgun zze() {
        return zza;
    }

    static /* synthetic */ void zzg(zzgun r0, zzguq r1) {
        r1.getClass();
        r0.zzd = r1;
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzh(zzgun r0, int r1) {
        r0.zze = r1;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzgul r6 = null;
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
        monitor-enter(zzgun.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgun.class);     // Catch: Throwable -> L15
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
        return new zzgum(r6);
    L24:
        return new zzgun();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u000b", new Object[]{"zzc", "zzd", "zze"});
    L29:
        return (byte) 1;
    }

    public final zzguq zzf() {
        zzguq r0 = this.zzd;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzguq.zze();
    }
}
