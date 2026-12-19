package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzam extends zzafz implements zzahi {
    private static final zzam zzb = null;
    private int zzd;
    private zzbu zze;
    private zzah zzf;
    private zzak zzg;

    static {
        zzam r0 = new zzam();
        zzb = r0;
        zzafz.zzI(zzam.class, r0);
    }

    private zzam() {
    }

    static /* synthetic */ zzam zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzai r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzal(r8);
    L17:
        return new zzam();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0000", new Object[]{"zzd", "zzf", "zzg", "zze"});
    L21:
        return (byte) 1;
    }
}
