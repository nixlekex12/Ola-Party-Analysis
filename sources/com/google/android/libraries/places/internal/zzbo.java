package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo extends zzafz implements zzahi {
    private static final zzbo zzb = null;
    private zzagh zzd;

    static {
        zzbo r0 = new zzbo();
        zzb = r0;
        zzafz.zzI(zzbo.class, r0);
    }

    private zzbo() {
        this.zzd = zzafz.zzB();
    }

    static /* synthetic */ zzbo zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r2, Object r3, Object r4) {
        int r5 = r2 - 1;
        if (r5 == 0) goto L22;
        if (r5 == 2) goto L20;
        if (r5 == 3) goto L18;
        zzbm r6 = null;
        if (r5 == 4) goto L16;
        if (r5 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzbn(r6);
    L18:
        return new zzbo();
    L20:
        return zzafz.zzF(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzbr.class});
    L22:
        return (byte) 1;
    }
}
