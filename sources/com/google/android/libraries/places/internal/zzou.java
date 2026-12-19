package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzou extends zzafz implements zzahi {
    private static final zzou zzb = null;
    private int zzd;
    private String zze;
    private String zzf;
    private boolean zzg;

    static {
        zzou r0 = new zzou();
        zzb = r0;
        zzafz.zzI(zzou.class, r0);
    }

    private zzou() {
        this.zze = "";
        this.zzf = "";
    }

    static /* synthetic */ zzou zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r4, Object r5, Object r6) {
        int r7 = r4 - 1;
        if (r7 == 0) goto L21;
        if (r7 == 2) goto L19;
        if (r7 == 3) goto L17;
        zzos r8 = null;
        if (r7 == 4) goto L15;
        if (r7 == 5) goto L13;
        return null;
    L13:
        return zzb;
    L15:
        return new zzot(r8);
    L17:
        return new zzou();
    L19:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L21:
        return (byte) 1;
    }
}
