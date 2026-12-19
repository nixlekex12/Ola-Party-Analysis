package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcix {
    public final int zza;
    public final int zzb;
    private final int zzc;

    private zzcix(int r1, int r2, int r3) {
        this.zzc = r1;
        this.zzb = r2;
        this.zza = r3;
    }

    public static zzcix zza() {
        return new zzcix(0, 0, 0);
    }

    public static zzcix zzb(int r2, int r3) {
        return new zzcix(1, r2, r3);
    }

    public static zzcix zzc(com.google.android.gms.ads.internal.client.zzq r2) {
        if (r2.zzd == false) goto L7;
        return new zzcix(3, 0, 0);
    L7:
        if (r2.zzi == false) goto L11;
        return new zzcix(2, 0, 0);
    L11:
        if (r2.zzh == false) goto L15;
        return zza();
    L15:
        return zzb(r2.zzf, r2.zzc);
    }

    public static zzcix zzd() {
        return new zzcix(5, 0, 0);
    }

    public static zzcix zze() {
        return new zzcix(4, 0, 0);
    }

    public final boolean zzf() {
        if (this.zzc != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzg() {
        if (this.zzc != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzh() {
        if (this.zzc != 5) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzi() {
        if (this.zzc != 3) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzj() {
        if (this.zzc != 4) goto L6;
        return true;
    L6:
        return false;
    }
}
