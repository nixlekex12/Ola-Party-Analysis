package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class zzafc {
    private final byte[] zza;
    private final int zzb;
    private int zzc;
    private int zzd;

    public zzafc(byte[] r1) {
        this.zza = r1;
        this.zzb = r1.length;
    }

    public final int zza() {
        return (this.zzc * 8) + this.zzd;
    }

    public final int zzb(int r7) {
        int r0 = this.zzc;
        int r1 = 8 - this.zzd;
        int r2 = r0 + 1;
        byte[] r3 = this.zza;
        int r4 = Math.min(r7, r1);
        int r5 = ((r3[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.zzd) & (255 >> (8 - r4));
    L3:
        if (r4 >= r7) goto L5;
        int r6 = r2 + 1;
        r5 = r5 | ((this.zza[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r4);
        r4 = r4 + 8;
        r2 = r6;
        goto L3
    L5:
        int r8 = r5 & ((-1) >>> (32 - r7));
        zzc(r7);
        return r8;
    }

    public final void zzc(int r5) {
        int r1 = r5 / 8;
        int r0 = this.zzc + r1;
        this.zzc = r0;
        int r2 = this.zzd + (r5 - (r1 * 8));
        this.zzd = r2;
        if (r2 <= 7) goto L5;
        r0 = r0 + 1;
        this.zzc = r0;
        r2 = r2 - 8;
        this.zzd = r2;
    L5:
        boolean r6 = false;
        if (r0 < 0) goto L12;
        int r3 = this.zzb;
        if (r0 < r3) goto L11;
        if (r0 != r3) goto L12;
        if (r2 != 0) goto L12;
    L11:
        r6 = true;
    L12:
        zzeq.zzf(r6);
    }

    public final boolean zzd() {
        int r0 = (this.zza[this.zzc] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> this.zzd;
        zzc(1);
        if (1 == (r0 & 1)) goto L6;
        return false;
    L6:
        return true;
    }
}
