package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzop extends zzafz implements zzahi {
    private static final zzop zzb = null;
    private int zzd;
    private zzoe zze;
    private int zzf;
    private int zzg;

    static {
        zzop r0 = new zzop();
        zzb = r0;
        zzafz.zzI(zzop.class, r0);
    }

    private zzop() {
    }

    static /* synthetic */ zzop zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzoc r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzon(r9);
    L16:
        return new zzop();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001\u0003င\u0002", new Object[]{"zzd", "zze", "zzf", zzoo.zza, "zzg"});
    L20:
        return (byte) 1;
    }
}
