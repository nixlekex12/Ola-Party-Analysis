package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpa extends zzafz implements zzahi {
    private static final zzpa zzb = null;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;

    static {
        zzpa r0 = new zzpa();
        zzb = r0;
        zzafz.zzI(zzpa.class, r0);
    }

    private zzpa() {
    }

    static /* synthetic */ zzpa zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzov r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzoy(r9);
    L16:
        return new zzpa();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဃ\u0001\u0003ဃ\u0002", new Object[]{"zzd", "zze", zzoz.zza, "zzf", "zzg"});
    L20:
        return (byte) 1;
    }
}
