package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaax extends zzafz implements zzahi {
    private static final zzaax zzb = null;

    static {
        zzaax r0 = new zzaax();
        zzb = r0;
        zzafz.zzI(zzaax.class, r0);
    }

    private zzaax() {
    }

    static /* synthetic */ zzaax zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r1, Object r2, Object r3) {
        int r4 = r1 - 1;
        if (r4 == 0) goto L22;
        zzya r5 = null;
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L18;
        if (r4 == 4) goto L16;
        if (r4 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzaaw(r5);
    L18:
        return new zzaax();
    L20:
        return zzafz.zzF(zzb, "\u0001\u0000", null);
    L22:
        return (byte) 1;
    }
}
