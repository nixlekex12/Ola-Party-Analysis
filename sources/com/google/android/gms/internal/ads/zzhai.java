package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhai extends zzham {
    private final InputStream zze;
    private final byte[] zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    /* synthetic */ zzhai(InputStream r1, int r2, zzhah r3) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        byte[] r4 = zzhcb.zzd;
        this.zze = r1;
        this.zzf = new byte[4096];
    }

    private final List zzK(int r7) throws IOException {
        ArrayList r0 = new ArrayList();
    L3:
        if (r7 <= 0) goto L12;
        int r1 = Math.min(r7, 4096);
        byte[] r2 = new byte[r1];
        int r3 = 0;
    L5:
        if (r3 >= r1) goto L11;
        int r4 = this.zze.read(r2, r3, r1 - r3);
        if (r4 == (-1)) goto L10;
        this.zzk += r4;
        r3 = r3 + r4;
        goto L5
    L10:
        throw zzhcd.zzj();
    L11:
        r7 = r7 - r1;
        r0.add(r2);
        goto L3
    L12:
        return r0;
    }

    private final void zzL() {
        int r0 = this.zzg + this.zzh;
        this.zzg = r0;
        int r1 = this.zzk + r0;
        int r2 = this.zzl;
        if (r1 <= r2) goto L6;
        int r3 = r1 - r2;
        this.zzh = r3;
        this.zzg = r0 - r3;
        return;
    L6:
        this.zzh = 0;
    }

    private final void zzM(int r3) throws IOException {
        if (zzN(r3) == false) goto L5;
        return;
    L5:
        if (r3 <= ((Integer.MAX_VALUE - this.zzk) - this.zzi)) goto L9;
        throw zzhcd.zzi();
    L9:
        throw zzhcd.zzj();
    }

    private final boolean zzN(int r8) throws IOException {
        int r0 = this.zzi;
        int r1 = r0 + r8;
        int r2 = this.zzg;
        if (r1 <= r2) goto L35;
        int r3 = this.zzk;
        if (r8 <= ((Integer.MAX_VALUE - r3) - r0)) goto L8;
        return false;
    L8:
        if (((r3 + r0) + r8) <= this.zzl) goto L10;
        return false;
    L10:
        if (r0 <= 0) goto L36;
        if (r2 <= r0) goto L13;
        byte[] r4 = this.zzf;
        System.arraycopy(r4, r0, r4, 0, r2 - r0);
    L13:
        r3 = this.zzk + r0;
        this.zzk = r3;
        r2 = this.zzg - r0;
        this.zzg = r2;
        this.zzi = 0;
    L36:
        int r5 = this.zze.read(this.zzf, r2, Math.min(4096 - r2, (Integer.MAX_VALUE - r3) - r2));     // Catch: zzhcd -> L31
        if (r5 == 0) goto L30;
        if (r5 < (-1)) goto L30;
        if (r5 > 4096) goto L30;
        if (r5 <= 0) goto L28;
        this.zzg += r5;
        zzL();
        if (this.zzg < r8) goto L27;
        return true;
    L27:
        return zzN(r8);
    L28:
        return false;
    L30:
        throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#read(byte[]) returned invalid result: " + r5 + "\nThe InputStream implementation is buggy.");
    L31:
        e = move-exception;
        e.zzk();
        throw e;
    L35:
        throw new IllegalStateException("refillBuffer() called when " + r8 + " bytes were already available in buffer");
    }

    private final byte[] zzO(int r5, boolean r6) throws IOException {
        byte[] r7 = zzP(r5);
        if (r7 == null) goto L5;
        return r7;
    L5:
        int r8 = this.zzi;
        int r0 = this.zzg;
        int r1 = r0 - r8;
        this.zzk += r0;
        this.zzi = 0;
        this.zzg = 0;
        List r2 = zzK(r5 - r1);
        byte[] r9 = new byte[r5];
        System.arraycopy(this.zzf, r8, r9, 0, r1);
        Iterator r10 = r2.iterator();
    L7:
        if (r10.hasNext() == false) goto L9;
        byte[] r3 = (byte[]) r10.next();
        int r4 = r3.length;
        System.arraycopy(r3, 0, r9, r1, r4);
        r1 = r1 + r4;
        goto L7
    L9:
        return r9;
    }

    private final byte[] zzP(int r6) throws IOException {
        if (r6 == 0) goto L4;
        int r0 = this.zzk;
        int r1 = this.zzi;
        int r2 = (r0 + r1) + r6;
        if (((-2147483647) + r2) > 0) goto L36;
        int r3 = this.zzl;
        if (r2 > r3) goto L33;
        int r4 = this.zzg - r1;
        int r5 = r6 - r4;
        if (r5 >= 4096) goto L39;
    L20:
        byte[] r7 = new byte[r6];
        System.arraycopy(this.zzf, this.zzi, r7, 0, r4);
        this.zzk += this.zzg;
        this.zzi = 0;
        this.zzg = 0;
    L21:
        if (r4 >= r6) goto L32;
        int r8 = this.zze.read(r7, r4, r6 - r4);     // Catch: zzhcd -> L29
        if (r8 == (-1)) goto L28;
        this.zzk += r8;
        r4 = r4 + r8;
        goto L21
    L28:
        throw zzhcd.zzj();
    L29:
        e = move-exception;
        e.zzk();
        throw e;
    L32:
        return r7;
    L39:
        if (r5 <= this.zze.available()) goto L20;
        return null;
    L17:
        e = move-exception;
        e.zzk();
        throw e;
    L33:
        zzB((r3 - r0) - r1);
        throw zzhcd.zzj();
    L36:
        throw zzhcd.zzi();
    L4:
        return zzhcb.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzA(int r1) {
        this.zzl = r1;
        zzL();
    }

    public final void zzB(int r9) throws IOException {
        int r0 = this.zzg;
        int r1 = this.zzi;
        int r2 = r0 - r1;
        if (r9 > r2) goto L8;
        if (r9 < 0) goto L8;
        this.zzi = r1 + r9;
        return;
    L8:
        if (r9 < 0) goto L42;
        int r3 = this.zzk;
        int r4 = r3 + r1;
        int r5 = this.zzl;
        if ((r4 + r9) > r5) goto L39;
        this.zzk = r4;
        this.zzg = 0;
        this.zzi = 0;
    L12:
        if (r2 >= r9) goto L31;
    L28:
        th = move-exception;
        this.zzk += r2;
        zzL();
        throw th;
    L14:
        long r6 = r9 - r2;
        long r7 = this.zze.skip(r6);     // Catch: zzhcd -> L25 Throwable -> L28
    L17:
        if (r7 < 0) goto L24;
        if (r7 > r6) goto L24;
        if (r7 == 0) goto L31;
        r2 = r2 + ((int) r7);
    L24:
        throw new IllegalStateException(String.valueOf(this.zze.getClass()) + "#skip returned invalid result: " + r7 + "\nThe InputStream implementation is buggy.");     // Catch: Throwable -> L28
    L25:
        e = move-exception;
        e.zzk();     // Catch: Throwable -> L28
        throw e;     // Catch: Throwable -> L28
    L31:
        this.zzk += r2;
        zzL();
        if (r2 >= r9) goto L51;
        int r8 = this.zzg;
        int r10 = r8 - this.zzi;
        this.zzi = r8;
    L34:
        zzM(1);
        int r11 = r9 - r10;
        int r12 = this.zzg;
        if (r11 <= r12) goto L37;
        r10 = r10 + r12;
        this.zzi = r12;
        goto L34
    L37:
        this.zzi = r11;
        return;
    L51:
        return;
    L39:
        zzB((r5 - r3) - r1);
        throw zzhcd.zzj();
    L42:
        throw zzhcd.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final boolean zzC() throws IOException {
        if (this.zzi == this.zzg) goto L5;
        return false;
    L5:
        if (zzN(1) == true) goto L9;
        return true;
    L9:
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
        if ((this.zzg - this.zzi) < 10) goto L36;
    L29:
        if (r1 >= 10) goto L35;
        byte[] r7 = this.zzf;
        int r3 = this.zzi;
        this.zzi = r3 + 1;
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
        if (this.zzi != this.zzg) goto L5;
        zzM(1);
    L5:
        byte[] r0 = this.zzf;
        int r1 = this.zzi;
        this.zzi = r1 + 1;
        return r0[r1];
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
        return this.zzk + this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zze(int r3) throws zzhcd {
        if (r3 < 0) goto L10;
        int r0 = this.zzk + this.zzi;
        int r1 = this.zzl;
        int r4 = r3 + r0;
        if (r4 > r1) goto L8;
        this.zzl = r4;
        zzL();
        return r1;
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
        int r0 = this.zzi;
        if ((this.zzg - r0) >= 4) goto L5;
        zzM(4);
        r0 = this.zzi;
    L5:
        byte[] r1 = this.zzf;
        this.zzi = r0 + 4;
        int r2 = r1[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = r1[r0 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r1[r0 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r1[r0 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r5 << 24;
        return r6 | (((r3 << 8) | r2) | (r4 << 16));
    }

    public final int zzj() throws IOException {
        int r0 = this.zzi;
        int r1 = this.zzg;
        if (r1 == r0) goto L37;
        byte[] r2 = this.zzf;
        int r3 = r0 + 1;
        byte r4 = r2[r0];
        if (r4 < 0) goto L10;
        this.zzi = r3;
        return r4;
    L10:
        if ((r1 - r3) < 9) goto L37;
        int r5 = r3 + 1;
        int r6 = r4 ^ (r2[r3] << 7);
        if (r6 >= 0) goto L14;
        int r7 = r6 ^ (-128);
    L34:
        this.zzi = r5;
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
        int r1 = this.zzi;
        if ((this.zzg - r1) >= 8) goto L5;
        zzM(8);
        r1 = this.zzi;
    L5:
        byte[] r2 = this.zzf;
        this.zzi = r1 + 8;
        long r4 = r2[r1];
        long r6 = (((long) r2[r1 + 1]) & 255) << 8;
        long r10 = r2[r1 + 2];
        long r12 = r2[r1 + 3];
        long r14 = r2[r1 + 4];
        long r8 = r2[r1 + 5];
        long r9 = r2[r1 + 6];
        long r3 = (((r4 & 255) | r6) | ((r10 & 255) << 16)) | ((r12 & 255) << 24);
        return ((((long) r2[r1 + 7]) & 255) << 56) | (((r3 | ((r14 & 255) << 32)) | ((r8 & 255) << 40)) | ((r9 & 255) << 48));
    }

    public final long zzr() throws IOException {
        int r0 = this.zzi;
        int r1 = this.zzg;
        if (r1 == r0) goto L45;
        byte[] r2 = this.zzf;
        int r3 = r0 + 1;
        byte r4 = r2[r0];
        if (r4 < 0) goto L10;
        this.zzi = r3;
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
        this.zzi = r5;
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
        int r1 = this.zzg;
        int r2 = this.zzi;
        if (r0 > (r1 - r2)) goto L8;
        if (r0 <= 0) goto L8;
        zzhac r3 = zzhac.zzv(this.zzf, r2, r0);
        this.zzi += r0;
        return r3;
    L8:
        if (r0 == 0) goto L10;
        if (r0 < 0) goto L22;
        byte[] r4 = zzP(r0);
        if (r4 != null) goto L24;
        int r5 = this.zzi;
        int r6 = this.zzg;
        int r7 = r6 - r5;
        this.zzk += r6;
        this.zzi = 0;
        this.zzg = 0;
        List r8 = zzK(r0 - r7);
        byte[] r9 = new byte[r0];
        System.arraycopy(this.zzf, r5, r9, 0, r7);
        Iterator r10 = r8.iterator();
    L17:
        if (r10.hasNext() == false) goto L20;
        byte[] r11 = (byte[]) r10.next();
        int r12 = r11.length;
        System.arraycopy(r11, 0, r9, r7, r12);
        r7 = r7 + r12;
        goto L17
    L20:
        return new zzgzy(r9);
    L24:
        return zzhac.zzv(r4, 0, r4.length);
    L22:
        throw zzhcd.zzf();
    L10:
        return zzhac.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzx() throws IOException {
        int r0 = zzj();
        if (r0 <= 0) goto L9;
        int r1 = this.zzg;
        int r2 = this.zzi;
        if (r0 > (r1 - r2)) goto L9;
        String r3 = new String(this.zzf, r2, r0, zzhcb.zzb);
        this.zzi += r0;
        return r3;
    L9:
        if (r0 != 0) goto L12;
        return "";
    L12:
        if (r0 < 0) goto L20;
        if (r0 > this.zzg) goto L18;
        zzM(r0);
        String r4 = new String(this.zzf, this.zzi, r0, zzhcb.zzb);
        this.zzi += r0;
        return r4;
    L18:
        return new String(zzO(r0, false), zzhcb.zzb);
    L20:
        throw zzhcd.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzy() throws IOException {
        int r0 = zzj();
        int r1 = this.zzi;
        int r2 = this.zzg;
        if (r0 > (r2 - r1)) goto L6;
        if (r0 <= 0) goto L6;
        byte[] r3 = this.zzf;
        this.zzi = r1 + r0;
    L15:
        return zzhff.zzh(r3, r1, r0);
    L6:
        if (r0 != 0) goto L9;
        return "";
    L9:
        if (r0 < 0) goto L17;
        if (r0 > r2) goto L12;
        zzM(r0);
        r3 = this.zzf;
        this.zzi = r0;
    L13:
        r1 = 0;
        goto L15
    L12:
        r3 = zzO(r0, false);
        goto L13
    L17:
        throw zzhcd.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzz(int r2) throws zzhcd {
        if (this.zzj != r2) goto L6;
        return;
    L6:
        throw zzhcd.zzb();
    }
}
