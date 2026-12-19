package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgvr extends zzhbo implements zzhdf {
    private static final zzgvr zza = null;
    private static volatile zzhdm zzb;

    static {
        zzgvr r0 = new zzgvr();
        zza = r0;
        zzhbo.zzca(zzgvr.class, r0);
    }

    private zzgvr() {
    }

    static /* synthetic */ zzgvr zza() {
        return zza;
    }

    public static zzgvr zzc() {
        return zza;
    }

    public static zzgvr zzd(zzhac r1, zzhay r2) throws zzhcd {
        return (zzgvr) zzhbo.zzbr(zza, r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r1, Object r2, Object r3) {
        zzhbn r4 = zzhbn.zza;
        zzgvp r5 = null;
        switch(r1.ordinal()) {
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
        zzhdm r6 = zzb;
        if (r6 == null) goto L9;
    L18:
        return r6;
    L9:
        monitor-enter(zzgvr.class);
        r6 = zzb;     // Catch: Throwable -> L15
        if (r6 != null) goto L13;
        r6 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r6;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzgvr.class);     // Catch: Throwable -> L15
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
        return new zzgvq(r5);
    L24:
        return new zzgvr();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0000", null);
    L29:
        return (byte) 1;
    }
}
