package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzada extends zzafz implements zzahi {
    private static final zzada zzb = null;
    private int zzd;
    private int zze;
    private zzacl zzf;

    static {
        zzada r0 = new zzada();
        zzb = r0;
        zzafz.zzI(zzada.class, r0);
    }

    private zzada() {
    }

    static /* synthetic */ zzada zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzya r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzacy(r8);
    L17:
        return new zzada();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", zzacz.zza, "zzf"});
    L21:
        return (byte) 1;
    }
}
