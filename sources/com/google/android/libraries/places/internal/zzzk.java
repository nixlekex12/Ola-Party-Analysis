package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzk extends zzafz implements zzahi {
    private static final zzzk zzb = null;
    private int zzd;
    private int zze;
    private zzagh zzf;
    private String zzg;
    private String zzh;
    private boolean zzi;
    private zzagh zzj;

    static {
        zzzk r0 = new zzzk();
        zzb = r0;
        zzafz.zzI(zzzk.class, r0);
    }

    private zzzk() {
        this.zzf = zzafz.zzB();
        this.zzg = "";
        this.zzh = "";
        this.zzj = zzafz.zzB();
    }

    public static zzzj zza() {
        return (zzzj) zzb.zzw();
    }

    static /* synthetic */ zzzk zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzzk r2, String r3) {
        zzagh r0 = r2.zzf;
        if (r0.zzc() == true) goto L5;
        r2.zzf = zzafz.zzC(r0);
    L5:
        r2.zzf.add(r3);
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
        return new zzzj(r10);
    L16:
        return new zzzk();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006\u001a", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
    L20:
        return (byte) 1;
    }
}
