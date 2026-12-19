package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzhae extends zzham {
    private final byte[] zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private final int zzi;
    private int zzj;
    private int zzk;

    /* synthetic */ zzhae(byte[] r1, int r2, int r3, boolean r4, zzhad r5) {
        super(null);
        this.zzk = Integer.MAX_VALUE;
        this.zze = r1;
        this.zzf = r3 + r2;
        this.zzh = r2;
        this.zzi = r2;
    }

    private final void zzK() {
        int r0 = this.zzf + this.zzg;
        this.zzf = r0;
        int r1 = r0 - this.zzi;
        int r2 = this.zzk;
        if (r1 <= r2) goto L6;
        int r3 = r1 - r2;
        this.zzg = r3;
        this.zzf = r0 - r3;
        return;
    L6:
        this.zzg = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzA(int r1) {
        this.zzk = r1;
        zzK();
    }

    public final void zzB(int r3) throws IOException {
        if (r3 < 0) goto L8;
        int r0 = this.zzf;
        int r1 = this.zzh;
        if (r3 > (r0 - r1)) goto L8;
        this.zzh = r1 + r3;
        return;
    L8:
        if (r3 >= 0) goto L12;
        throw zzhcd.zzf();
    L12:
        throw zzhcd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final boolean zzC() throws IOException {
        if (this.zzh != this.zzf) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final boolean zzD() throws IOException {
        if (zzr() == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final boolean zzE(int r6) throws IOException {
        int r0 = r6 & 7;
        int r1 = 0;
        if (r0 == 0) goto L28;
        if (r0 != 1) goto L6;
        zzB(8);
        return true;
    L6:
        if (r0 != 2) goto L8;
        zzB(zzj());
        return true;
    L8:
        if (r0 == 3) goto L17;
        if (r0 != 4) goto L11;
        return false;
    L11:
        if (r0 != 5) goto L15;
        zzB(4);
        return true;
    L15:
        throw zzhcd.zza();
    L17:
        int r2 = zzm();
        if (r2 == 0) goto L21;
        if (zzE(r2) == true) goto L17;
    L21:
        zzz(((r6 >>> 3) << 3) | 4);
        return true;
    L28:
        if ((this.zzf - this.zzh) < 10) goto L36;
    L29:
        if (r1 >= 10) goto L35;
        byte[] r7 = this.zze;
        int r3 = this.zzh;
        this.zzh = r3 + 1;
        if (r7[r3] >= 0) goto L40;
        r1 = r1 + 1;
    L40:
        return true;
    L35:
        throw zzhcd.zze();
    L36:
        if (r1 >= 10) goto L42;
        if (zza() >= 0) goto L40;
        r1 = r1 + 1;
        goto L36
    L42:
        throw zzhcd.zze();
    }

    public final byte zza() throws IOException {
        int r0 = this.zzh;
        if (r0 == this.zzf) goto L7;
        byte[] r1 = this.zze;
        this.zzh = r0 + 1;
        return r1[r0];
    L7:
        throw zzhcd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final double zzb() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final float zzc() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzd() {
        return this.zzh - this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zze(int r3) throws zzhcd {
        if (r3 < 0) goto L14;
        int r4 = r3 + (this.zzh - this.zzi);
        if (r4 < 0) goto L12;
        int r0 = this.zzk;
        if (r4 > r0) goto L10;
        this.zzk = r4;
        zzK();
        return r0;
    L10:
        throw zzhcd.zzj();
    L12:
        throw zzhcd.zzg();
    L14:
        throw zzhcd.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzf() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzg() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzh() throws IOException {
        return zzj();
    }

    public final int zzi() throws IOException {
        int r0 = this.zzh;
        if ((this.zzf - r0) < 4) goto L7;
        byte[] r1 = this.zze;
        this.zzh = r0 + 4;
        int r2 = r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = r1[r0 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r1[r0 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r1[r0 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r5 << 24;
        return r6 | (((r3 << 8) | r2) | (r4 << 16));
    L7:
        throw zzhcd.zzj();
    }

    public final int zzj() throws IOException {
        int r0 = this.zzh;
        int r1 = this.zzf;
        if (r1 == r0) goto L37;
        byte[] r2 = this.zze;
        int r3 = r0 + 1;
        byte r4 = r2[r0];
        if (r4 < 0) goto L10;
        this.zzh = r3;
        return r4;
    L10:
        if ((r1 - r3) < 9) goto L37;
        int r5 = r3 + 1;
        int r6 = r4 ^ (r2[r3] << 7);
        if (r6 >= 0) goto L14;
        int r7 = r6 ^ (-128);
    L34:
        this.zzh = r5;
        return r7;
    L14:
        int r8 = r5 + 1;
        int r9 = r6 ^ (r2[r5] << 14);
        if (r9 < 0) goto L18;
        r7 = r9 ^ 16256;
    L17:
        r5 = r8;
        goto L34
    L18:
        r5 = r8 + 1;
        int r10 = r9 ^ (r2[r8] << 21);
        if (r10 >= 0) goto L21;
        r7 = r10 ^ (-2080896);
        goto L34
    L21:
        r8 = r5 + 1;
        byte r11 = r2[r5];
        r7 = (r10 ^ (r11 << 28)) ^ 266354560;
        if (r11 >= 0) goto L17;
        r5 = r8 + 1;
        if (r2[r8] >= 0) goto L34;
        r8 = r5 + 1;
        if (r2[r5] >= 0) goto L17;
        r5 = r8 + 1;
        if (r2[r8] >= 0) goto L34;
        r8 = r5 + 1;
        if (r2[r5] >= 0) goto L17;
        r5 = r8 + 1;
        if (r2[r8] >= 0) goto L34;
    L37:
        return (int) zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzk() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzl() throws IOException {
        return zzham.zzF(zzj());
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzm() throws IOException {
        if (zzC() == false) goto L6;
        this.zzj = 0;
        return 0;
    L6:
        int r0 = zzj();
        this.zzj = r0;
        if ((r0 >>> 3) == 0) goto L10;
        return r0;
    L10:
        throw zzhcd.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zzn() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final long zzo() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final long zzp() throws IOException {
        return zzr();
    }

    public final long zzq() throws IOException {
        int r1 = this.zzh;
        if ((this.zzf - r1) < 8) goto L7;
        byte[] r2 = this.zze;
        this.zzh = r1 + 8;
        long r4 = r2[r1];
        long r6 = (((long) r2[r1 + 1]) & 255) << 8;
        long r10 = r2[r1 + 2];
        long r12 = r2[r1 + 3];
        long r14 = r2[r1 + 4];
        long r8 = r2[r1 + 5];
        long r9 = r2[r1 + 6];
        long r3 = (((r4 & 255) | r6) | ((r10 & 255) << 16)) | ((r12 & 255) << 24);
        return ((((long) r2[r1 + 7]) & 255) << 56) | (((r3 | ((r14 & 255) << 32)) | ((r8 & 255) << 40)) | ((r9 & 255) << 48));
    L7:
        throw zzhcd.zzj();
    }

    public final long zzr() throws IOException {
        int r0 = this.zzh;
        int r1 = this.zzf;
        if (r1 == r0) goto L45;
        byte[] r2 = this.zze;
        int r3 = r0 + 1;
        byte r4 = r2[r0];
        if (r4 < 0) goto L10;
        this.zzh = r3;
        return r4;
    L10:
        if ((r1 - r3) < 9) goto L45;
        int r5 = r3 + 1;
        int r6 = r4 ^ (r2[r3] << 7);
        if (r6 >= 0) goto L15;
        int r7 = r6 ^ (-128);
    L14:
        long r8 = r7;
    L42:
        this.zzh = r5;
        return r8;
    L15:
        int r9 = r5 + 1;
        int r10 = r6 ^ (r2[r5] << 14);
        if (r10 < 0) goto L19;
        long r11 = r10 ^ 16256;
    L18:
        r5 = r9;
        r8 = r11;
        goto L42
    L19:
        r5 = r9 + 1;
        int r12 = r10 ^ (r2[r9] << 21);
        if (r12 >= 0) goto L22;
        r7 = r12 ^ (-2080896);
        goto L14
    L22:
        r9 = r5 + 1;
        long r13 = ((long) r12) ^ (((long) r2[r5]) << 28);
        if (r13 < 0) goto L26;
        long r14 = 266354560;
    L25:
        r11 = r13 ^ r14;
        goto L18
    L26:
        int r15 = r9 + 1;
        long r16 = r13 ^ (((long) r2[r9]) << 35);
        if (r16 >= 0) goto L31;
        long r17 = -34093383808L;
    L29:
        r8 = r17 ^ r16;
    L30:
        r5 = r15;
        goto L42
    L31:
        r9 = r15 + 1;
        r13 = r16 ^ (((long) r2[r15]) << 42);
        if (r13 < 0) goto L34;
        r14 = 4363953127296L;
        goto L25
    L34:
        r15 = r9 + 1;
        r16 = r13 ^ (((long) r2[r9]) << 49);
        if (r16 >= 0) goto L37;
        r17 = -558586000294016L;
        goto L29
    L37:
        r9 = r15 + 1;
        r11 = (r16 ^ (((long) r2[r15]) << 56)) ^ 71499008037633920L;
        if (r11 >= 0) goto L18;
        r15 = r9 + 1;
        if (r2[r9] < 0) goto L45;
        r8 = r11;
    L45:
        return zzs();
    }

    final long zzs() throws IOException {
        int r0 = 0;
        long r1 = 0;
    L4:
        if (r0 >= 64) goto L10;
        byte r3 = zza();
        r1 = r1 | (((long) (r3 & 127)) << r0);
        if ((r3 & 128) == 0) goto L7;
        r0 = r0 + 7;
        goto L4
    L7:
        return r1;
    L10:
        throw zzhcd.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final long zzt() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final long zzu() throws IOException {
        return zzham.zzH(zzr());
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final long zzv() throws IOException {
        return zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final zzhac zzw() throws IOException {
        int r0 = zzj();
        if (r0 <= 0) goto L9;
        int r1 = this.zzf;
        int r2 = this.zzh;
        if (r0 > (r1 - r2)) goto L9;
        zzhac r3 = zzhac.zzv(this.zze, r2, r0);
        this.zzh += r0;
        return r3;
    L9:
        if (r0 == 0) goto L22;
        if (r0 <= 0) goto L16;
        int r4 = this.zzf;
        int r5 = this.zzh;
        if (r0 > (r4 - r5)) goto L16;
        int r6 = r0 + r5;
        this.zzh = r6;
        return new zzgzy(Arrays.copyOfRange(this.zze, r5, r6));
    L16:
        if (r0 > 0) goto L20;
        throw zzhcd.zzf();
    L20:
        throw zzhcd.zzj();
    L22:
        return zzhac.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzx() throws IOException {
        int r0 = zzj();
        if (r0 <= 0) goto L9;
        int r1 = this.zzf;
        int r2 = this.zzh;
        if (r0 > (r1 - r2)) goto L9;
        String r3 = new String(this.zze, r2, r0, zzhcb.zzb);
        this.zzh += r0;
        return r3;
    L9:
        if (r0 != 0) goto L12;
        return "";
    L12:
        if (r0 >= 0) goto L16;
        throw zzhcd.zzf();
    L16:
        throw zzhcd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzy() throws IOException {
        int r0 = zzj();
        if (r0 <= 0) goto L9;
        int r1 = this.zzf;
        int r2 = this.zzh;
        if (r0 > (r1 - r2)) goto L9;
        String r3 = zzhff.zzh(this.zze, r2, r0);
        this.zzh += r0;
        return r3;
    L9:
        if (r0 != 0) goto L12;
        return "";
    L12:
        if (r0 > 0) goto L16;
        throw zzhcd.zzf();
    L16:
        throw zzhcd.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzz(int r2) throws zzhcd {
        if (this.zzj != r2) goto L6;
        return;
    L6:
        throw zzhcd.zzb();
    }
}
