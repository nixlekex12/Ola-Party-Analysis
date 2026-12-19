package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabf extends zzafz implements zzahi {
    private static final zzabf zzb = null;
    private int zzd;
    private int zze;
    private zzagh zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private String zzj;
    private boolean zzk;

    static {
        zzabf r0 = new zzabf();
        zzb = r0;
        zzafz.zzI(zzabf.class, r0);
    }

    private zzabf() {
        this.zzf = zzafz.zzB();
        this.zzj = "";
    }

    static /* synthetic */ zzabf zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzya r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzabe(r10);
    L16:
        return new zzabf();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001a\u0003င\u0001\u0004ဌ\u0002\u0005ဂ\u0003\u0006ဈ\u0004\u0007ဇ\u0005", new Object[]{"zzd", "zze", zzyy.zza, "zzf", "zzg", "zzh", zzabi.zza, "zzi", "zzj", "zzk"});
    L20:
        return (byte) 1;
    }
}
