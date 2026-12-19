package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzuk extends zzafz implements zzahi {
    private static final zzagf zzb = null;
    private static final zzagf zzd = null;
    private static final zzuk zze = null;
    private int zzf;
    private zzagh zzg;
    private long zzh;
    private zzage zzi;
    private zzage zzj;

    static {
        zzb = new zzuf();
        zzd = new zzug();
        zzuk r0 = new zzuk();
        zze = r0;
        zzafz.zzI(zzuk.class, r0);
    }

    private zzuk() {
        this.zzg = zzafz.zzB();
        this.zzi = zzafz.zzz();
        this.zzj = zzafz.zzz();
    }

    static /* synthetic */ zzuk zza() {
        return zze;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L17;
        if (r9 == 3) goto L16;
        zzto r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zze;
    L14:
        return new zzuh(r10);
    L16:
        return new zzuk();
    L17:
        zzagd r0 = zzpd.zza;
        return zzafz.zzF(zze, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u001b\u0002ဂ\u0000\u0003,\u0004,", new Object[]{"zzf", "zzg", zzuj.class, "zzh", "zzi", r0, "zzj", r0});
    L20:
        return (byte) 1;
    }
}
