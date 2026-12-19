package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzad extends zzafz implements zzahi {
    private static final zzad zzb = null;
    private int zzd;
    private zzbu zze;
    private boolean zzf;
    private zzagh zzg;
    private zzagh zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;

    static {
        zzad r0 = new zzad();
        zzb = r0;
        zzafz.zzI(zzad.class, r0);
    }

    private zzad() {
        this.zzg = zzafz.zzB();
        this.zzh = zzafz.zzB();
    }

    static /* synthetic */ zzad zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r7, Object r8, Object r9) {
        int r10 = r7 - 1;
        if (r10 == 0) goto L20;
        if (r10 == 2) goto L18;
        if (r10 == 3) goto L16;
        zzab r11 = null;
        if (r10 == 4) goto L14;
        if (r10 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzac(r11);
    L16:
        return new zzad();
    L18:
        return zzafz.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003\u001b\u0004\u001b\u0005င\u0002\u0006င\u0003\u0007င\u0004\bင\u0005\tဂ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", zzaq.class, "zzh", zzaq.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
    L20:
        return (byte) 1;
    }
}
