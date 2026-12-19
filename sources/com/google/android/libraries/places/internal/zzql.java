package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzql extends zzafz implements zzahi {
    private static final zzql zzb = null;
    private int zzd;
    private boolean zze;
    private long zzf;

    static {
        zzql r0 = new zzql();
        zzb = r0;
        zzafz.zzI(zzql.class, r0);
    }

    private zzql() {
    }

    static /* synthetic */ zzql zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r3, Object r4, Object r5) {
        int r6 = r3 - 1;
        if (r6 == 0) goto L21;
        if (r6 == 2) goto L19;
        if (r6 == 3) goto L17;
        zzqf r7 = null;
        if (r6 == 4) goto L15;
        if (r6 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzqk(r7);
    L17:
        return new zzql();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဃ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L21:
        return (byte) 1;
    }
}
