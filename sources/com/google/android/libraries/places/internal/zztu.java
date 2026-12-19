package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zztu extends zzafz implements zzahi {
    private static final zztu zzb = null;
    private int zzd;
    private String zze;
    private int zzf;
    private zzagh zzg;

    static {
        zztu r0 = new zztu();
        zzb = r0;
        zzafz.zzI(zztu.class, r0);
    }

    private zztu() {
        this.zze = "";
        this.zzg = zzafz.zzB();
    }

    static /* synthetic */ zztu zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L20;
        if (r8 == 2) goto L18;
        if (r8 == 3) goto L16;
        zzto r9 = null;
        if (r8 == 4) goto L14;
        if (r8 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zztr(r9);
    L16:
        return new zztu();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", zztt.class});
    L20:
        return (byte) 1;
    }
}
