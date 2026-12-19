package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfnq extends zzhbo implements zzhdf {
    private static final zzfnq zza = null;
    private static volatile zzhdm zzb;
    private String zzc;

    static {
        zzfnq r0 = new zzfnq();
        zza = r0;
        zzhbo.zzca(zzfnq.class, r0);
    }

    private zzfnq() {
        this.zzc = "";
    }

    static /* synthetic */ zzfnq zza() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r1, Object r2, Object r3) {
        zzhbn r4 = zzhbn.zza;
        zzfno r5 = null;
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
        monitor-enter(zzfnq.class);
        r6 = zzb;     // Catch: Throwable -> L15
        if (r6 != null) goto L13;
        r6 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r6;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzfnq.class);     // Catch: Throwable -> L15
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
        return new zzfnp(r5);
    L24:
        return new zzfnq();
    L26:
        return zzhbo.zzbR(zza, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"zzc"});
    L29:
        return (byte) 1;
    }
}
