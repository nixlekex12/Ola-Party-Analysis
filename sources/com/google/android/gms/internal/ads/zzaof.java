package com.google.android.gms.internal.ads;

import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzaof {
    private static final byte[] zzd = null;
    public int zza;
    public int zzb;
    public byte[] zzc;
    private boolean zze;
    private int zzf;

    static {
        zzd = new byte[]{0, 0, 1};
    }

    public zzaof(int r1) {
        this.zzc = new byte[TJ.FLAG_FORCESSE3];
    }

    public final void zza(byte[] r4, int r5, int r6) {
        if (this.zze == true) goto L5;
        return;
    L5:
        int r7 = r6 - r5;
        byte[] r0 = this.zzc;
        int r1 = r0.length;
        int r2 = this.zza + r7;
        if (r1 >= r2) goto L8;
        this.zzc = Arrays.copyOf(r0, r2 + r2);
    L8:
        System.arraycopy(r4, r5, this.zzc, this.zza, r7);
        this.zza += r7;
    }

    public final void zzb() {
        this.zze = false;
        this.zza = 0;
        this.zzf = 0;
    }

    public final boolean zzc(int r9, int r10) {
        int r0 = this.zzf;
        if (r0 == 0) goto L25;
        if (r0 == 1) goto L21;
        if (r0 == 2) goto L18;
        if (r0 == 3) goto L14;
        if (r9 == 179) goto L11;
        if (r9 == 181) goto L11;
    L27:
        zza(zzd, 0, 3);
        return false;
    L11:
        this.zza -= r10;
        this.zze = false;
        return true;
    L14:
        if ((r9 & 240) != 32) goto L22;
        this.zzb = this.zza;
        this.zzf = 4;
    L22:
        zzfk.zzf("H263Reader", "Unexpected start code value");
        zzb();
        goto L27
    L18:
        if (r9 > 31) goto L22;
        this.zzf = 3;
        goto L27
    L21:
        if (r9 != 181) goto L22;
        this.zzf = 2;
        goto L27
    L25:
        if (r9 != 176) goto L27;
        this.zzf = 1;
        this.zze = true;
        goto L27
    }
}
