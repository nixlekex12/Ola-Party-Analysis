package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzw extends zzafz implements zzahi {
    private static final zzzw zzb = null;
    private int zzd;
    private String zze;
    private zzqs zzf;
    private zzzk zzg;
    private byte zzh;

    static {
        zzzw r0 = new zzzw();
        zzb = r0;
        zzafz.zzI(zzzw.class, r0);
    }

    private zzzw() {
        this.zzh = 2;
        this.zze = "";
    }

    public static zzzv zza() {
        return (zzzv) zzb.zzw();
    }

    static /* synthetic */ zzzw zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzzw r0, zzzk r1) {
        r0.zzg = r1;
        r0.zzd |= 4;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r5, Object r6, Object r7) {
        int r8 = r5 - 1;
        if (r8 == 0) goto L24;
        byte r9 = 1;
        if (r8 == 2) goto L22;
        if (r8 == 3) goto L20;
        zzya r2 = null;
        if (r8 == 4) goto L18;
        if (r8 == 5) goto L16;
        if (r6 != null) goto L13;
        r9 = 0;
    L13:
        this.zzh = r9;
        return null;
    L16:
        return zzb;
    L18:
        return new zzzv(r2);
    L20:
        return new zzzw();
    L22:
        return zzafz.zzF(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
    L24:
        return Byte.valueOf(this.zzh);
    }
}
