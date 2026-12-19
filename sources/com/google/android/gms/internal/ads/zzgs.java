package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgs {
    private byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;

    public zzgs(byte[] r1, int r2, int r3) {
        this.zza = r1;
        this.zzc = r2;
        this.zzb = r3;
        zzh();
    }

    private final int zzg() {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (zzf() == true) goto L6;
        r1 = r1 + 1;
        goto L4
    L6:
        int r2 = 1 << r1;
        if (r1 <= 0) goto L10;
        r0 = zza(r1);
    L10:
        return (r2 - 1) + r0;
    }

    private final void zzh() {
        int r0 = this.zzc;
        boolean r1 = true;
        if (r0 < 0) goto L10;
        int r3 = this.zzb;
        if (r0 < r3) goto L11;
        if (r0 != r3) goto L10;
        if (this.zzd != 0) goto L10;
    L11:
        zzeq.zzf(r1);
        return;
    L10:
        r1 = false;
        goto L11
    }

    private final boolean zzi(int r4) {
        if (r4 >= 2) goto L5;
        return false;
    L5:
        if (r4 >= this.zzb) goto L16;
        byte[] r0 = this.zza;
        if (r0[r4] == 3) goto L9;
        return false;
    L9:
        if (r0[r4 - 2] == 0) goto L11;
        return false;
    L11:
        if (r0[r4 - 1] != 0) goto L19;
        return true;
    L19:
        return false;
    L16:
        return false;
    }

    public final int zza(int r10) {
        this.zzd += r10;
        int r1 = 0;
    L3:
        int r2 = this.zzd;
        int r3 = 2;
        if (r2 <= 8) goto L9;
        int r4 = r2 - 8;
        this.zzd = r4;
        byte[] r5 = this.zza;
        int r6 = this.zzc;
        r1 = r1 | ((r5[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r4);
        if (true == zzi(r6 + 1)) goto L8;
        r3 = 1;
    L8:
        this.zzc = r6 + r3;
        goto L3
    L9:
        byte[] r7 = this.zza;
        int r8 = this.zzc;
        int r9 = r1 | ((r7[r8] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r2));
        int r11 = 32 - r10;
        if (r2 != 8) goto L15;
        this.zzd = 0;
        if (true == zzi(r8 + 1)) goto L14;
        r3 = 1;
    L14:
        this.zzc = r8 + r3;
    L15:
        int r12 = ((-1) >>> r11) & r9;
        zzh();
        return r12;
    }

    public final int zzb() {
        int r0 = zzg();
        int r1 = r0 % 2;
        int r2 = 1;
        int r3 = r0 + 1;
        if (r1 != 0) goto L6;
        r2 = -1;
    L6:
        return r2 * (r3 / 2);
    }

    public final int zzc() {
        return zzg();
    }

    public final void zzd() {
        int r1 = 1;
        int r0 = this.zzd + 1;
        this.zzd = r0;
        if (r0 != 8) goto L9;
        this.zzd = 0;
        int r2 = this.zzc;
        if (true != zzi(r2 + 1)) goto L8;
        r1 = 2;
    L8:
        this.zzc = r2 + r1;
    L9:
        zzh();
    }

    public final void zze(int r5) {
        int r0 = this.zzc;
        int r1 = r5 / 8;
        int r2 = r0 + r1;
        this.zzc = r2;
        int r3 = this.zzd + (r5 - (r1 * 8));
        this.zzd = r3;
        if (r3 <= 7) goto L5;
        this.zzc = r2 + 1;
        this.zzd = r3 - 8;
    L5:
        r0 = r0 + 1;
        if (r0 > this.zzc) goto L10;
        if (zzi(r0) == false) goto L5;
        this.zzc++;
        r0 = r0 + 2;
        goto L5
    L10:
        zzh();
    }

    public final boolean zzf() {
        int r0 = this.zza[this.zzc] & (TJ.FLAG_FORCESSE3 >> this.zzd);
        zzd();
        if (r0 == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
