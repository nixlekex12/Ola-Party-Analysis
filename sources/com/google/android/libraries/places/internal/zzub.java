package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzub extends zzafz implements zzahi {
    private static final zzub zzb = null;
    private int zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private zzagh zzk;
    private int zzl;

    static {
        zzub r0 = new zzub();
        zzb = r0;
        zzafz.zzI(zzub.class, r0);
    }

    private zzub() {
        this.zze = "";
        this.zzk = zzafz.zzB();
    }

    static /* synthetic */ zzub zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzto r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzua(r10);
    L16:
        return new zzub();
    L18:
        return zzafz.zzF(zzb, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007\u001b\bင\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzty.class, "zzl"});
    L20:
        return (byte) 1;
    }
}
