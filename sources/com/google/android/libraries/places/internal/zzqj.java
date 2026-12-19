package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqj extends zzafz implements zzahi {
    private static final zzqj zzb = null;
    private int zzd;
    private Object zze;

    static {
        zzqj r0 = new zzqj();
        zzb = r0;
        zzafz.zzI(zzqj.class, r0);
    }

    private zzqj() {
    }

    static /* synthetic */ zzqj zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzqf r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzqi(r9);
    L16:
        return new zzqj();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zze", "zzd", zzqn.class, zzqh.class, zzql.class});
    L20:
        return (byte) 1;
    }
}
