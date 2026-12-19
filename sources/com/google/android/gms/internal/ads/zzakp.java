package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzakp {
    public final int zza;
    public final int zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final zzan zzf;
    public final int zzg;

    @Nullable
    public final long[] zzh;

    @Nullable
    public final long[] zzi;
    public final int zzj;

    @Nullable
    private final zzakq[] zzk;

    public zzakp(int r1, int r2, long r3, long r5, long r7, zzan r9, int r10, @Nullable zzakq[] r11, int r12, @Nullable long[] r13, @Nullable long[] r14) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r5;
        this.zze = r7;
        this.zzf = r9;
        this.zzg = r10;
        this.zzk = r11;
        this.zzj = r12;
        this.zzh = r13;
        this.zzi = r14;
    }

    @Nullable
    public final zzakq zza(int r2) {
        return this.zzk[r2];
    }
}
