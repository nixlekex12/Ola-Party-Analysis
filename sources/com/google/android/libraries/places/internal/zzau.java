package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzau extends zzafz implements zzahi {
    private static final zzau zzb = null;
    private int zzd;
    private zzbu zze;
    private zzah zzf;

    static {
        zzau r0 = new zzau();
        zzb = r0;
        zzafz.zzI(zzau.class, r0);
    }

    private zzau() {
    }

    static /* synthetic */ zzau zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzas r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzat(r7);
    L17:
        return new zzau();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0000", new Object[]{"zzd", "zzf", "zze"});
    L21:
        return (byte) 1;
    }
}
