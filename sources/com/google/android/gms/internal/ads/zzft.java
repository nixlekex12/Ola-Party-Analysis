package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzft {
    public byte[] zza;
    private int zzb;
    private int zzc;
    private int zzd;

    public zzft() {
        this.zza = zzgd.zzf;
    }

    public zzft(byte[] r1, int r2) {
        this.zza = r1;
        this.zzd = r2;
    }

    private final void zzp() {
        int r0 = this.zzb;
        boolean r1 = true;
        if (r0 < 0) goto L10;
        int r3 = this.zzd;
        if (r0 < r3) goto L11;
        if (r0 != r3) goto L10;
        if (this.zzc != 0) goto L10;
    L11:
        zzeq.zzf(r1);
        return;
    L10:
        r1 = false;
        goto L11
    }

    public final int zza() {
        return ((this.zzd - this.zzb) * 8) - this.zzc;
    }

    public final int zzb() {
        if (this.zzc != 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        return this.zzb;
    L5:
        r0 = false;
        goto L6
    }

    public final int zzc() {
        return (this.zzb * 8) + this.zzc;
    }

    public final int zzd(int r8) {
        if (r8 != 0) goto L5;
        return 0;
    L5:
        this.zzc += r8;
        int r1 = 0;
    L6:
        int r2 = this.zzc;
        if (r2 <= 8) goto L9;
        int r3 = r2 - 8;
        this.zzc = r3;
        byte[] r4 = this.zza;
        int r5 = this.zzb;
        this.zzb = r5 + 1;
        r1 = r1 | ((r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r3);
        goto L6
    L9:
        byte[] r6 = this.zza;
        int r7 = this.zzb;
        int r9 = r1 | ((r6[r7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r2));
        int r10 = 32 - r8;
        if (r2 != 8) goto L12;
        this.zzc = 0;
        this.zzb = r7 + 1;
    L12:
        int r11 = ((-1) >>> r10) & r9;
        zzp();
        return r11;
    }

    public final void zze() {
        if (this.zzc != 0) goto L5;
        return;
    L5:
        this.zzc = 0;
        this.zzb++;
        zzp();
    }

    public final void zzf(int r10, int r11) {
        int r12 = Math.min(8 - this.zzc, 14);
        int r2 = this.zzc;
        int r3 = (8 - r2) - r12;
        byte[] r4 = this.zza;
        int r5 = this.zzb;
        byte r6 = (byte) (((65280 >> r2) | ((1 << r3) - 1)) & r4[r5]);
        r4[r5] = r6;
        int r13 = 14 - r12;
        int r14 = r10 & 16383;
        r4[r5] = (byte) (r6 | ((r14 >>> r13) << r3));
        int r7 = r5 + 1;
    L3:
        if (r13 <= 8) goto L5;
        r13 = r13 - 8;
        this.zza[r7] = (byte) (r14 >>> r13);
        r7 = r7 + 1;
        goto L3
    L5:
        int r0 = 8 - r13;
        byte[] r8 = this.zza;
        byte r9 = (byte) (r8[r7] & ((1 << r0) - 1));
        r8[r7] = r9;
        r8[r7] = (byte) (((r14 & ((1 << r13) - 1)) << r0) | r9);
        zzm(14);
        zzp();
    }

    public final void zzg(byte[] r9, int r10, int r11) {
        int r0 = 0;
    L3:
        int r1 = r11 >> 3;
        if (r0 >= r1) goto L6;
        byte[] r2 = this.zza;
        int r4 = this.zzb;
        int r5 = r4 + 1;
        this.zzb = r5;
        byte r6 = r2[r4];
        int r7 = this.zzc;
        byte r8 = (byte) (r6 << r7);
        r9[r0] = r8;
        r9[r0] = (byte) (((r2[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> (8 - r7)) | r8);
        r0 = r0 + 1;
        goto L3
    L6:
        int r12 = r11 & 7;
        if (r12 != 0) goto L9;
        return;
    L9:
        byte r3 = (byte) (r9[r1] & (255 >> r12));
        r9[r1] = r3;
        int r13 = this.zzc;
        if ((r13 + r12) <= 8) goto L12;
        byte[] r14 = this.zza;
        int r15 = this.zzb;
        this.zzb = r15 + 1;
        r3 = (byte) (r3 | ((r14[r15] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << r13));
        r9[r1] = r3;
        r13 = r13 - 8;
    L12:
        int r16 = r13 + r12;
        this.zzc = r16;
        byte[] r17 = this.zza;
        int r18 = this.zzb;
        r9[r1] = (byte) (((byte) (((255 & r17[r18]) >> (8 - r16)) << (8 - r12))) | r3);
        if (r16 != 8) goto L15;
        this.zzc = 0;
        this.zzb = r18 + 1;
    L15:
        zzp();
    }

    public final void zzh(byte[] r3, int r4, int r5) {
        if (this.zzc != 0) goto L5;
        boolean r6 = true;
    L6:
        zzeq.zzf(r6);
        System.arraycopy(this.zza, this.zzb, r3, 0, r5);
        this.zzb += r5;
        zzp();
        return;
    L5:
        r6 = false;
        goto L6
    }

    public final void zzi(zzfu r3) {
        zzj(r3.zzM(), r3.zze());
        zzk(r3.zzd() * 8);
    }

    public final void zzj(byte[] r1, int r2) {
        this.zza = r1;
        this.zzb = 0;
        this.zzc = 0;
        this.zzd = r2;
    }

    public final void zzk(int r2) {
        int r0 = r2 / 8;
        this.zzb = r0;
        this.zzc = r2 - (r0 * 8);
        zzp();
    }

    public final void zzl() {
        int r0 = this.zzc + 1;
        this.zzc = r0;
        if (r0 != 8) goto L5;
        this.zzc = 0;
        this.zzb++;
    L5:
        zzp();
    }

    public final void zzm(int r4) {
        int r1 = r4 / 8;
        int r0 = this.zzb + r1;
        this.zzb = r0;
        int r2 = this.zzc + (r4 - (r1 * 8));
        this.zzc = r2;
        if (r2 <= 7) goto L5;
        this.zzb = r0 + 1;
        this.zzc = r2 - 8;
    L5:
        zzp();
    }

    public final void zzn(int r2) {
        if (this.zzc != 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        this.zzb += r2;
        zzp();
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final boolean zzo() {
        int r0 = this.zza[this.zzb] & (TJ.FLAG_FORCESSE3 >> this.zzc);
        zzl();
        if (r0 == 0) goto L6;
        return true;
    L6:
        return false;
    }
}
