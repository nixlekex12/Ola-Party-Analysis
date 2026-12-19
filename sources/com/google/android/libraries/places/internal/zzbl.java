package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbl extends zzafz implements zzahi {
    private static final zzagf zzb = null;
    private static final zzbl zzd = null;
    private int zze;
    private zzage zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private float zzk;

    static {
        zzb = new zzbj();
        zzbl r0 = new zzbl();
        zzd = r0;
        zzafz.zzI(zzbl.class, r0);
    }

    private zzbl() {
        this.zzf = zzafz.zzz();
    }

    static /* synthetic */ zzbl zza() {
        return zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L17;
        if (r9 == 3) goto L16;
        zzbf r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzd;
    L14:
        return new zzbk(r10);
    L16:
        return new zzbl();
    L17:
        zzagd r1 = zzbg.zza;
        return zzafz.zzF(zzd, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001,\u0002ဌ\u0000\u0003ဌ\u0001\u0004င\u0002\u0005ဂ\u0003\u0006ခ\u0004", new Object[]{"zze", "zzf", zzar.zza, "zzg", r1, "zzh", r1, "zzi", "zzj", "zzk"});
    L20:
        return (byte) 1;
    }
}
