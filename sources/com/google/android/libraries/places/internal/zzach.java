package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzach extends zzafz implements zzahi {
    private static final zzach zzb = null;
    private int zzd;
    private zzqs zze;
    private int zzf;
    private int zzg;
    private String zzh;
    private int zzi;
    private byte zzj;

    static {
        zzach r0 = new zzach();
        zzb = r0;
        zzafz.zzI(zzach.class, r0);
    }

    private zzach() {
        this.zzj = 2;
        this.zzh = "";
    }

    static /* synthetic */ zzach zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L23;
        byte r10 = 1;
        if (r9 == 2) goto L21;
        if (r9 == 3) goto L19;
        zzya r3 = null;
        if (r9 == 4) goto L17;
        if (r9 == 5) goto L15;
        if (r7 != null) goto L12;
        r10 = 0;
    L12:
        this.zzj = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzacf(r3);
    L19:
        return new zzach();
    L21:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0001\u0001ᐉ\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005ဌ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzacg.zza});
    L23:
        return Byte.valueOf(this.zzj);
    }
}
