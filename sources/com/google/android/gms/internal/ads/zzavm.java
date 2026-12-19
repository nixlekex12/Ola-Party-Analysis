package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzavm {
    private final byte[] zza;
    private int zzb;
    private int zzc;

    public zzavm(byte[] r8) {
        this.zza = new byte[256];
        int r2 = 0;
    L3:
        if (r2 >= 256) goto L5;
        this.zza[r2] = (byte) r2;
        r2 = r2 + 1;
        goto L3
    L5:
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r3 >= 256) goto L8;
        byte[] r5 = this.zza;
        byte r6 = r5[r3];
        r4 = ((r4 + r6) + r8[r3 % r8.length]) & 255;
        r5[r3] = r5[r4];
        r5[r4] = r6;
        r3 = r3 + 1;
        goto L6
    L8:
        this.zzb = 0;
        this.zzc = 0;
    }

    public final void zza(byte[] r8) {
        int r0 = this.zzb;
        int r1 = this.zzc;
        int r2 = 0;
    L4:
        if (r2 >= 256) goto L6;
        byte[] r3 = this.zza;
        r0 = (r0 + 1) & 255;
        byte r4 = r3[r0];
        r1 = (r1 + r4) & 255;
        r3[r0] = r3[r1];
        r3[r1] = r4;
        byte r5 = r8[r2];
        r8[r2] = (byte) (r3[(r3[r0] + r4) & 255] ^ r5);
        r2 = r2 + 1;
        goto L4
    L6:
        this.zzb = r0;
        this.zzc = r1;
    }
}
