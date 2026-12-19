package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzakr {
    public zzajy zza;
    public long zzb;
    public long zzc;
    public int zzd;
    public int zze;
    public long[] zzf;
    public int[] zzg;
    public int[] zzh;
    public long[] zzi;
    public boolean[] zzj;
    public boolean zzk;
    public boolean[] zzl;

    @Nullable
    public zzakq zzm;
    public final zzfu zzn;
    public boolean zzo;
    public long zzp;
    public boolean zzq;

    public zzakr() {
        this.zzf = new long[0];
        this.zzg = new int[0];
        this.zzh = new int[0];
        this.zzi = new long[0];
        this.zzj = new boolean[0];
        this.zzl = new boolean[0];
        this.zzn = new zzfu();
    }

    public final void zza(int r2) {
        this.zzn.zzH(r2);
        this.zzk = true;
        this.zzo = true;
    }

    public final boolean zzb(int r2) {
        if (this.zzk == true) goto L5;
        return false;
    L5:
        if (this.zzl[r2] == false) goto L10;
        return true;
    L10:
        return false;
    }
}
