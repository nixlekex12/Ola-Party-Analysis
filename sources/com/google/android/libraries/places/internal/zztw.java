package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zztw extends zzafz implements zzahi {
    private static final zztw zzb = null;
    private int zzd;
    private String zze;
    private int zzf;
    private int zzg;
    private float zzh;
    private float zzi;
    private float zzj;
    private long zzk;

    static {
        zztw r0 = new zztw();
        zzb = r0;
        zzafz.zzI(zztw.class, r0);
    }

    private zztw() {
        this.zze = "";
    }

    static /* synthetic */ zztw zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzto r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zztv(r10);
    L16:
        return new zztw();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ဂ\u0006", new Object[]{"zzd", "zze", "zzf", zzun.zza, "zzg", "zzh", "zzi", "zzj", "zzk"});
    L20:
        return (byte) 1;
    }
}
