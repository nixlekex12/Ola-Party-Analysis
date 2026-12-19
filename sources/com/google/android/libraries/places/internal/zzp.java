package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends zzafz implements zzahi {
    private static final zzp zzb = null;
    private int zzd;
    private zzaa zze;
    private int zzf;

    static {
        zzp r0 = new zzp();
        zzb = r0;
        zzafz.zzI(zzp.class, r0);
    }

    private zzp() {
    }

    static /* synthetic */ zzp zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zza r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzn(r8);
    L17:
        return new zzp();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဌ\u0001", new Object[]{"zzd", "zze", "zzf", zzo.zza});
    L21:
        return (byte) 1;
    }
}
