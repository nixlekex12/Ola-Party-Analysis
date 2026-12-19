package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzps extends zzafz implements zzahi {
    private static final zzps zzb = null;
    private int zzd;
    private zzage zze;
    private zzage zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private int zzj;

    static {
        zzps r0 = new zzps();
        zzb = r0;
        zzafz.zzI(zzps.class, r0);
    }

    private zzps() {
        this.zze = zzafz.zzz();
        this.zzf = zzafz.zzz();
    }

    static /* synthetic */ zzps zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzpo r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzpr(r10);
    L16:
        return new zzps();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0016\u0002\u0016\u0003င\u0000\u0004င\u0001\u0005ဂ\u0002\u0006င\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L20:
        return (byte) 1;
    }
}
