package com.google.android.gms.internal.ads;

import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzaod {
    private static final byte[] zzd = null;
    public int zza;
    public int zzb;
    public byte[] zzc;
    private boolean zze;

    static {
        zzd = new byte[]{0, 0, 1};
    }

    public zzaod(int r1) {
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
        this.zzb = 0;
    }

    public final boolean zzc(int r4, int r5) {
        if (this.zze == false) goto L12;
        int r0 = this.zza - r5;
        this.zza = r0;
        if (this.zzb == 0) goto L7;
    L9:
        this.zze = false;
        return true;
    L7:
        if (r4 != 181) goto L9;
        this.zzb = r0;
    L14:
        zza(zzd, 0, 3);
        return false;
    L12:
        if (r4 != 179) goto L14;
        this.zze = true;
        goto L14
    }
}
