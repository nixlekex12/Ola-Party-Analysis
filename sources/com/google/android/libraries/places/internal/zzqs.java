package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzqs extends zzafz implements zzahi {
    private static final zzqs zzb = null;
    private int zzd;
    private zzqq zze;
    private zzqq zzf;
    private byte zzg;

    static {
        zzqs r0 = new zzqs();
        zzb = r0;
        zzafz.zzI(zzqs.class, r0);
    }

    private zzqs() {
        this.zzg = 2;
    }

    static /* synthetic */ zzqs zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L24;
        byte r8 = 1;
        if (r7 == 2) goto L22;
        if (r7 == 3) goto L20;
        zzqo r2 = null;
        if (r7 == 4) goto L18;
        if (r7 == 5) goto L16;
        if (r5 != null) goto L13;
        r8 = 0;
    L13:
        this.zzg = r8;
        return null;
    L16:
        return zzb;
    L18:
        return new zzqr(r2);
    L20:
        return new zzqs();
    L22:
        return zzafz.zzF(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᐉ\u0000\u0002ᐉ\u0001", new Object[]{"zzd", "zze", "zzf"});
    L24:
        return Byte.valueOf(this.zzg);
    }
}
