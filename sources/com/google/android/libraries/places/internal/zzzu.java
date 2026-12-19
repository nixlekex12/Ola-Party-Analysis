package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzu extends zzafz implements zzahi {
    private static final zzzu zzb = null;
    private int zzd;
    private String zze;
    private zzqq zzf;
    private String zzg;
    private zzagh zzh;
    private String zzi;
    private String zzj;
    private byte zzk;

    static {
        zzzu r0 = new zzzu();
        zzb = r0;
        zzafz.zzI(zzzu.class, r0);
    }

    private zzzu() {
        this.zzk = 2;
        this.zze = "";
        this.zzg = "";
        this.zzh = zzafz.zzB();
        this.zzi = "";
        this.zzj = "";
    }

    static /* synthetic */ zzzu zza() {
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
        this.zzk = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzzt(r3);
    L19:
        return new zzzu();
    L21:
        return zzafz.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဈ\u0002\u0004\u001a\u0005ဈ\u0003\u0006ဈ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L23:
        return Byte.valueOf(this.zzk);
    }
}
