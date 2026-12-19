package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzace extends zzafz implements zzahi {
    private static final zzace zzb = null;
    private zzagh zzd;
    private zzagh zze;

    static {
        zzace r0 = new zzace();
        zzb = r0;
        zzafz.zzI(zzace.class, r0);
    }

    private zzace() {
        this.zzd = zzafz.zzB();
        this.zze = zzafz.zzB();
    }

    static /* synthetic */ zzace zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzya r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzacd(r7);
    L17:
        return new zzace();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zzd", "zze", zzyf.class});
    L21:
        return (byte) 1;
    }
}
