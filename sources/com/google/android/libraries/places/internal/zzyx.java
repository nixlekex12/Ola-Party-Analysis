package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzyx extends zzafz implements zzahi {
    private static final zzyx zzb = null;
    private int zzd;
    private zzage zze;
    private zzagh zzf;
    private String zzg;
    private boolean zzh;
    private int zzi;

    static {
        zzyx r0 = new zzyx();
        zzb = r0;
        zzafz.zzI(zzyx.class, r0);
    }

    private zzyx() {
        this.zze = zzafz.zzz();
        this.zzf = zzafz.zzB();
        this.zzg = "";
    }

    static /* synthetic */ zzyx zza() {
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
        return new zzyw(r10);
    L16:
        return new zzyx();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001\u0016\u0002\u001a\u0003ဈ\u0000\u0004ဇ\u0001\u0005ဋ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
    L20:
        return (byte) 1;
    }
}
