package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class zzya implements zzzg {
    protected final zzde zza;
    protected final int zzb;
    protected final int[] zzc;
    private final zzan[] zzd;
    private int zze;

    public zzya(zzde r4, int[] r5, int r6) {
        int r7 = r5.length;
        int r0 = 0;
        if (r7 <= 0) goto L5;
        boolean r1 = true;
    L6:
        zzeq.zzf(r1);
        r4.getClass();
        this.zza = r4;
        this.zzb = r7;
        this.zzd = new zzan[r7];
        int r8 = 0;
    L8:
        if (r8 >= r5.length) goto L10;
        this.zzd[r8] = r4.zzb(r5[r8]);
        r8 = r8 + 1;
        goto L8
    L10:
        Arrays.sort(this.zzd, new zzxz());
        this.zzc = new int[this.zzb];
    L12:
        if (r0 >= this.zzb) goto L14;
        this.zzc[r0] = r4.zza(this.zzd[r0]);
        r0 = r0 + 1;
        goto L12
    L14:
        return;
    L5:
        r1 = false;
        goto L6
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L15;
        zzya r6 = (zzya) r5;
        if (this.zza.equals(r6.zza) == false) goto L15;
        if (Arrays.equals(this.zzc, r6.zzc) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zze;
        if (r0 != 0) goto L6;
        int r1 = (System.identityHashCode(this.zza) * 31) + Arrays.hashCode(this.zzc);
        this.zze = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final int zza(int r2) {
        return this.zzc[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final int zzb(int r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzb) goto L9;
        if (this.zzc[r0] == r3) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final int zzc() {
        return this.zzc.length;
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final zzan zzd(int r2) {
        return this.zzd[r2];
    }

    @Override // com.google.android.gms.internal.ads.zzzk
    public final zzde zze() {
        return this.zza;
    }
}
