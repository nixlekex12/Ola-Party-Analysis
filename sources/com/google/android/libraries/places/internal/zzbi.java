package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbi extends zzafz implements zzahi {
    private static final zzbi zzb = null;
    private int zzd;
    private zzah zze;
    private zzbl zzf;
    private zzbu zzg;

    static {
        zzbi r0 = new zzbi();
        zzb = r0;
        zzafz.zzI(zzbi.class, r0);
    }

    private zzbi() {
    }

    static /* synthetic */ zzbi zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzbf r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzbh(r8);
    L17:
        return new zzbi();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
