package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaav extends zzafz implements zzahi {
    private static final zzaav zzb = null;
    private int zzd;
    private zzqq zze;
    private byte zzf;

    static {
        zzaav r0 = new zzaav();
        zzb = r0;
        zzafz.zzI(zzaav.class, r0);
    }

    private zzaav() {
        this.zzf = 2;
    }

    static /* synthetic */ zzaav zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L25;
        byte r8 = 1;
        if (r7 == 2) goto L23;
        if (r7 == 3) goto L21;
        zzya r2 = null;
        if (r7 == 4) goto L19;
        if (r7 == 5) goto L17;
        if (r5 != null) goto L14;
        r8 = 0;
    L14:
        this.zzf = r8;
        return null;
    L17:
        return zzb;
    L19:
        return new zzaau(r2);
    L21:
        return new zzaav();
    L23:
        return zzafz.zzF(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001ᐉ\u0000", new Object[]{"zzd", "zze"});
    L25:
        return Byte.valueOf(this.zzf);
    }
}
