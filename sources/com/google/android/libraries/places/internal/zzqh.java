package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqh extends zzafz implements zzahi {
    private static final zzqh zzb = null;

    static {
        zzqh r0 = new zzqh();
        zzb = r0;
        zzafz.zzI(zzqh.class, r0);
    }

    private zzqh() {
    }

    static /* synthetic */ zzqh zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r1, Object r2, Object r3) {
        int r4 = r1 - 1;
        if (r4 == 0) goto L22;
        zzqf r5 = null;
        if (r4 == 2) goto L20;
        if (r4 == 3) goto L18;
        if (r4 == 4) goto L16;
        if (r4 == 5) goto L14;
        return null;
    L14:
        return zzb;
    L16:
        return new zzqg(r5);
    L18:
        return new zzqh();
    L20:
        return zzafz.zzF(zzb, "\u0001\u0000", null);
    L22:
        return (byte) 1;
    }
}
