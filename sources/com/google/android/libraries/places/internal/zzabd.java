package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabd extends zzafz implements zzahi {
    private static final zzagf zzb = null;
    private static final zzabd zzd = null;
    private zzage zze;

    static {
        zzb = new zzabb();
        zzabd r0 = new zzabd();
        zzd = r0;
        zzafz.zzI(zzabd.class, r0);
    }

    private zzabd() {
        this.zze = zzafz.zzz();
    }

    static /* synthetic */ zzabd zza() {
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
        return new zzabc(r6);
    L18:
        return new zzabd();
    L20:
        return zzafz.zzF(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zze", zzadb.zza});
    L22:
        return (byte) 1;
    }
}
