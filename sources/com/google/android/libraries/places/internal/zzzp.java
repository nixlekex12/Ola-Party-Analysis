package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzp extends zzafz implements zzahi {
    private static final zzzp zzb = null;
    private int zzd;
    private String zze;
    private String zzf;
    private zzzk zzg;
    private zzqs zzh;
    private int zzi;
    private String zzj;
    private int zzk;
    private int zzl;
    private String zzm;
    private int zzn;
    private byte zzo;

    static {
        zzzp r0 = new zzzp();
        zzb = r0;
        zzafz.zzI(zzzp.class, r0);
    }

    private zzzp() {
        this.zzo = 2;
        this.zze = "";
        this.zzf = "";
        this.zzi = 1;
        this.zzj = "";
        this.zzm = "";
    }

    static /* synthetic */ zzzp zza() {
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
        this.zzo = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzzl(r3);
    L19:
        return new zzzp();
    L21:
        return zzafz.zzF(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005ဌ\u0004\u0006ဈ\u0005\u0007ဌ\u0006\bင\u0007\tဈ\b\nဌ\t", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", zzzm.zza, "zzj", "zzk", zzzo.zza, "zzl", "zzm", "zzn", zzzn.zza});
    L23:
        return Byte.valueOf(this.zzo);
    }
}
