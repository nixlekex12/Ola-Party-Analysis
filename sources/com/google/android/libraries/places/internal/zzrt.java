package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrt extends zzafz implements zzahi {
    private static final zzrt zzb = null;
    private int zzd;
    private zznm zze;
    private long zzf;
    private long zzg;

    static {
        zzrt r0 = new zzrt();
        zzb = r0;
        zzafz.zzI(zzrt.class, r0);
    }

    private zzrt() {
    }

    static /* synthetic */ zzrt zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzri r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzrs(r8);
    L17:
        return new zzrt();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
