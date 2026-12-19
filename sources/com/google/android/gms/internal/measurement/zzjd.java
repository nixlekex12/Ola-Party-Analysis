package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zzjd extends zzjf {
    private final byte[] zzb;
    private int zzc;
    private int zzd;
    private int zze;

    /* synthetic */ zzjd(byte[] r1, int r2, int r3, boolean r4, zzjc r5) {
        super(null);
        this.zze = Integer.MAX_VALUE;
        this.zzb = r1;
    }

    public final int zza(int r4) throws zzkm {
        int r5 = this.zze;
        this.zze = 0;
        int r1 = this.zzc + this.zzd;
        this.zzc = r1;
        if (r1 <= 0) goto L5;
        this.zzd = r1;
        this.zzc = 0;
    L6:
        return r5;
    L5:
        this.zzd = 0;
        goto L6
    }
}
