package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzaja {
    private static final long[] zza = null;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    static {
        zza = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public zzaja() {
        this.zzb = new byte[8];
    }

    public static int zzb(int r7) {
        int r0 = 0;
    L4:
        if (r0 >= 8) goto L9;
        int r1 = r0 + 1;
        if ((zza[r0] & ((long) r7)) != 0) goto L13;
        r0 = r1;
        goto L4
    L13:
        return r1;
    L9:
        return -1;
    }

    public static long zzc(byte[] r7, int r8, boolean r9) {
        long r0 = ((long) r7[0]) & 255;
        if (r9 == false) goto L5;
        r0 = r0 & (~zza[r8 - 1]);
    L5:
        int r10 = 1;
    L6:
        if (r10 >= r8) goto L8;
        r0 = (r0 << 8) | (((long) r7[r10]) & 255);
        r10 = r10 + 1;
        goto L6
    L8:
        return r0;
    }

    public final int zza() {
        return this.zzd;
    }

    public final long zzd(zzadv r5, boolean r6, boolean r7, int r8) throws IOException {
        if (this.zzc == 0) goto L5;
    L13:
        int r9 = this.zzd;
        if (r9 <= r8) goto L17;
        this.zzc = 0;
        return -2;
    L17:
        if (r9 == 1) goto L19;
        ((zzadi) r5).zzn(this.zzb, 1, r9 - 1, false);
    L19:
        this.zzc = 0;
        return zzc(this.zzb, this.zzd, r7);
    L5:
        if (r5.zzn(this.zzb, 0, 1, r6) == true) goto L8;
        return -1;
    L8:
        int r10 = zzb(this.zzb[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        this.zzd = r10;
        if (r10 == (-1)) goto L12;
        this.zzc = 1;
        goto L13
    L12:
        throw new IllegalStateException("No valid varint length mask found");
    }

    public final void zze() {
        this.zzc = 0;
        this.zzd = 0;
    }
}
