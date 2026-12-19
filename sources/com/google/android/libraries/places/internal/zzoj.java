package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzoj extends zzafz implements zzahi {
    private static final zzoj zzb = null;
    private int zzd;
    private zzagh zze;
    private int zzf;

    static {
        zzoj r0 = new zzoj();
        zzb = r0;
        zzafz.zzI(zzoj.class, r0);
    }

    private zzoj() {
        this.zze = zzafz.zzB();
    }

    static /* synthetic */ zzoj zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzoc r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzoi(r8);
    L17:
        return new zzoj();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002င\u0000", new Object[]{"zzd", "zze", zzoe.class, "zzf"});
    L21:
        return (byte) 1;
    }
}
