package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaar extends zzafz implements zzahi {
    private static final zzagf zzb = null;
    private static final zzaar zzd = null;
    private zzage zze;

    static {
        zzb = new zzaap();
        zzaar r0 = new zzaar();
        zzd = r0;
        zzafz.zzI(zzaar.class, r0);
    }

    private zzaar() {
        this.zze = zzafz.zzz();
    }

    static /* synthetic */ zzaar zza() {
        return zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r2, Object r3, Object r4) {
        int r5 = r2 - 1;
        if (r5 == 0) goto L22;
        if (r5 == 2) goto L20;
        if (r5 == 3) goto L18;
        zzya r6 = null;
        if (r5 == 4) goto L16;
        if (r5 == 5) goto L14;
        return null;
    L14:
        return zzd;
    L16:
        return new zzaaq(r6);
    L18:
        return new zzaar();
    L20:
        return zzafz.zzF(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zze", zzyc.zza});
    L22:
        return (byte) 1;
    }
}
