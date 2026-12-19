package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zznm extends zzafz implements zzahi {
    private static final zznm zzb = null;
    private int zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private String zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;

    static {
        zznm r0 = new zznm();
        zzb = r0;
        zzafz.zzI(zznm.class, r0);
    }

    private zznm() {
        this.zze = "";
        this.zzh = "";
    }

    public static zznh zza() {
        return (zznh) zzb.zzw();
    }

    static /* synthetic */ zznm zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zznm r1, String r2) {
        r1.zzd |= 1;
        r1.zze = r2;
    }

    static /* synthetic */ void zze(zznm r1, int r2) {
        r1.zzd |= 2;
        r1.zzf = r2;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzng r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zznh(r10);
    L16:
        return new zznm();
    L18:
        return zzafz.zzF(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005င\u0004\u0006ဌ\u0005\u0007ဌ\u0006\bဌ\u0007\tဌ\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzni.zza, "zzk", zznk.zza, "zzl", zznj.zza, "zzm", zznl.zza});
    L20:
        return (byte) 1;
    }
}
