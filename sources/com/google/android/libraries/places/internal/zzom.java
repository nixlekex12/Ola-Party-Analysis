package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzom extends zzafz implements zzahi {
    private static final zzom zzb = null;
    private int zzd;
    private int zze;
    private String zzf;

    static {
        zzom r0 = new zzom();
        zzb = r0;
        zzafz.zzI(zzom.class, r0);
    }

    private zzom() {
        this.zzf = "";
    }

    static /* synthetic */ zzom zza() {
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
        return new zzok(r8);
    L17:
        return new zzom();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzol.zza, "zzf"});
    L21:
        return (byte) 1;
    }
}
