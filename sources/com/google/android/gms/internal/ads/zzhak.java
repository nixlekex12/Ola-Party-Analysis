package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
final class zzhak extends zzham {
    private final ByteBuffer zze;
    private final long zzf;
    private long zzg;
    private long zzh;
    private final long zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    /* synthetic */ zzhak(ByteBuffer r3, boolean r4, zzhaj r5) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        this.zze = r3;
        long r6 = zzhfa.zze(r3);
        this.zzf = r6;
        this.zzg = ((long) r3.limit()) + r6;
        long r7 = r6 + ((long) r3.position());
        this.zzh = r7;
        this.zzi = r7;
    }

    private final int zzK() {
        return (int) (this.zzg - this.zzh);
    }

    private final void zzL() {
        long r0 = this.zzg + ((long) this.zzj);
        this.zzg = r0;
        int r3 = (int) (r0 - this.zzi);
        int r2 = this.zzl;
        if (r3 <= r2) goto L6;
        int r4 = r3 - r2;
        this.zzj = r4;
        this.zzg = r0 - ((long) r4);
        return;
    L6:
        this.zzj = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzA(int r1) {
        this.zzl = r1;
        zzL();
    }

    public final void zzB(int r5) throws IOException {
        if (r5 >= 0) goto L4;
    L8:
        if (r5 >= 0) goto L12;
        throw zzhcd.zzf();
    L12:
        throw zzhcd.zzj();
    L4:
        if (r5 > zzK()) goto L8;
        this.zzh += (long) r5;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final boolean zzC() throws IOException {
        if (this.zzh != this.zzg) goto L6;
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
    public final boolean zzE(int r8) throws IOException {
        int r0 = r8 & 7;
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
        zzz(((r8 >>> 3) << 3) | 4);
        return true;
    L28:
        if (zzK() < 10) goto L36;
    L29:
        if (r1 >= 10) goto L35;
        long r3 = this.zzh;
        this.zzh = 1 + r3;
        if (zzhfa.zza(r3) >= 0) goto L40;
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
        long r0 = this.zzh;
        if (r0 == this.zzg) goto L7;
        this.zzh = 1 + r0;
        return zzhfa.zza(r0);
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
        return (int) (this.zzh - this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zze(int r2) throws zzhcd {
        if (r2 < 0) goto L10;
        int r3 = r2 + zzd();
        int r0 = this.zzl;
        if (r3 > r0) goto L8;
        this.zzl = r3;
        zzL();
        return r0;
    L8:
        throw zzhcd.zzj();
    L10:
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
        long r0 = this.zzh;
        if ((this.zzg - r0) < 4) goto L7;
        this.zzh = 4 + r0;
        int r2 = zzhfa.zza(r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = zzhfa.zza(1 + r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = zzhfa.zza(2 + r0) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r1 = (zzhfa.zza(r0 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        return r1 | (((r3 << 8) | r2) | (r4 << 16));
    L7:
        throw zzhcd.zzj();
    }

    public final int zzj() throws IOException {
        long r0 = this.zzh;
        if (this.zzg == r0) goto L36;
        long r4 = r0 + 1;
        byte r1 = zzhfa.zza(r0);
        if (r1 < 0) goto L10;
        this.zzh = r4;
        return r1;
    L10:
        if ((this.zzg - r4) < 9) goto L36;
        long r6 = r4 + 1;
        int r2 = r1 ^ (zzhfa.zza(r4) << 7);
        if (r2 >= 0) goto L14;
        int r3 = r2 ^ (-128);
    L33:
        this.zzh = r6;
        return r3;
    L14:
        long r5 = r6 + 1;
        int r7 = r2 ^ (zzhfa.zza(r6) << 14);
        if (r7 < 0) goto L18;
        r3 = r7 ^ 16256;
    L17:
        r6 = r5;
        goto L33
    L18:
        r6 = r5 + 1;
        int r8 = r7 ^ (zzhfa.zza(r5) << 21);
        if (r8 >= 0) goto L21;
        r3 = r8 ^ (-2080896);
        goto L33
    L21:
        r5 = r6 + 1;
        byte r9 = zzhfa.zza(r6);
        r3 = (r8 ^ (r9 << 28)) ^ 266354560;
        if (r9 >= 0) goto L17;
        r6 = r5 + 1;
        if (zzhfa.zza(r5) >= 0) goto L33;
        r5 = r6 + 1;
        if (zzhfa.zza(r6) >= 0) goto L17;
        r6 = r5 + 1;
        if (zzhfa.zza(r5) >= 0) goto L33;
        r5 = r6 + 1;
        if (zzhfa.zza(r6) >= 0) goto L17;
        r6 = r5 + 1;
        if (zzhfa.zza(r5) >= 0) goto L33;
    L36:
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
        this.zzk = 0;
        return 0;
    L6:
        int r0 = zzj();
        this.zzk = r0;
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
        long r1 = this.zzh;
        if ((this.zzg - r1) < 8) goto L7;
        this.zzh = 8 + r1;
        long r3 = zzhfa.zza(r1);
        long r5 = zzhfa.zza(1 + r1);
        long r7 = zzhfa.zza(2 + r1);
        long r9 = zzhfa.zza(3 + r1);
        long r11 = zzhfa.zza(4 + r1);
        long r13 = zzhfa.zza(5 + r1);
        long r14 = zzhfa.zza(6 + r1);
        long r4 = ((((r3 & 255) | ((r5 & 255) << 8)) | ((r7 & 255) << 16)) | ((r9 & 255) << 24)) | ((r11 & 255) << 32);
        return ((((long) zzhfa.zza(r1 + 7)) & 255) << 56) | ((r4 | ((r13 & 255) << 40)) | ((r14 & 255) << 48));
    L7:
        throw zzhcd.zzj();
    }

    public final long zzr() throws IOException {
        long r0 = this.zzh;
        if (this.zzg == r0) goto L44;
        long r4 = r0 + 1;
        byte r1 = zzhfa.zza(r0);
        if (r1 < 0) goto L10;
        this.zzh = r4;
        return r1;
    L10:
        if ((this.zzg - r4) < 9) goto L44;
        long r6 = r4 + 1;
        int r2 = r1 ^ (zzhfa.zza(r4) << 7);
        if (r2 >= 0) goto L15;
        int r3 = r2 ^ (-128);
    L14:
        long r5 = r3;
    L41:
        this.zzh = r6;
        return r5;
    L15:
        long r7 = r6 + 1;
        int r8 = r2 ^ (zzhfa.zza(r6) << 14);
        if (r8 < 0) goto L19;
        r5 = r8 ^ 16256;
    L18:
        r6 = r7;
        goto L41
    L19:
        r6 = r7 + 1;
        int r9 = r8 ^ (zzhfa.zza(r7) << 21);
        if (r9 >= 0) goto L22;
        r3 = r9 ^ (-2080896);
        goto L14
    L22:
        r7 = r6 + 1;
        long r10 = ((long) r9) ^ (((long) zzhfa.zza(r6)) << 28);
        if (r10 < 0) goto L26;
        long r11 = 266354560;
    L25:
        r5 = r10 ^ r11;
        goto L18
    L26:
        long r12 = r7 + 1;
        long r13 = r10 ^ (((long) zzhfa.zza(r7)) << 35);
        if (r13 >= 0) goto L30;
        long r14 = -34093383808L;
    L29:
        r5 = r13 ^ r14;
        r6 = r12;
        goto L41
    L30:
        r7 = r12 + 1;
        r10 = r13 ^ (((long) zzhfa.zza(r12)) << 42);
        if (r10 < 0) goto L33;
        r11 = 4363953127296L;
        goto L25
    L33:
        r12 = r7 + 1;
        r13 = r10 ^ (((long) zzhfa.zza(r7)) << 49);
        if (r13 >= 0) goto L36;
        r14 = -558586000294016L;
        goto L29
    L36:
        r7 = r12 + 1;
        r5 = (r13 ^ (((long) zzhfa.zza(r12)) << 56)) ^ 71499008037633920L;
        if (r5 >= 0) goto L18;
        long r15 = 1 + r7;
        if (zzhfa.zza(r7) < 0) goto L44;
        r6 = r15;
    L44:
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
        if (r0 > 0) goto L5;
    L9:
        if (r0 == 0) goto L11;
        if (r0 >= 0) goto L16;
        throw zzhcd.zzf();
    L16:
        throw zzhcd.zzj();
    L11:
        return zzhac.zzb;
    L5:
        if (r0 > zzK()) goto L9;
        byte[] r1 = new byte[r0];
        long r9 = r0;
        zzhfa.zzo(this.zzh, r1, 0, r9);
        this.zzh += r9;
        return new zzgzy(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzx() throws IOException {
        int r0 = zzj();
        if (r0 > 0) goto L5;
    L9:
        if (r0 != 0) goto L12;
        return "";
    L12:
        if (r0 >= 0) goto L16;
        throw zzhcd.zzf();
    L16:
        throw zzhcd.zzj();
    L5:
        if (r0 > zzK()) goto L9;
        byte[] r1 = new byte[r0];
        long r9 = r0;
        zzhfa.zzo(this.zzh, r1, 0, r9);
        String r2 = new String(r1, zzhcb.zzb);
        this.zzh += r9;
        return r2;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzy() throws IOException {
        int r0 = zzj();
        if (r0 > 0) goto L5;
    L9:
        if (r0 != 0) goto L12;
        return "";
    L12:
        if (r0 > 0) goto L16;
        throw zzhcd.zzf();
    L16:
        throw zzhcd.zzj();
    L5:
        if (r0 > zzK()) goto L9;
        String r1 = zzhff.zzg(this.zze, (int) (this.zzh - this.zzf), r0);
        this.zzh += (long) r0;
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzz(int r2) throws zzhcd {
        if (this.zzk != r2) goto L6;
        return;
    L6:
        throw zzhcd.zzb();
    }
}
