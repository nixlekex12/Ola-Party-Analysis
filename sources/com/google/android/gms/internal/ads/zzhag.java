package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzhag extends zzham {
    private final Iterable zze;
    private final Iterator zzf;
    private ByteBuffer zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;

    /* synthetic */ zzhag(Iterable r1, int r2, boolean r3, zzhaf r4) {
        super(null);
        this.zzj = Integer.MAX_VALUE;
        this.zzh = r2;
        this.zze = r1;
        this.zzf = r1.iterator();
        this.zzl = 0;
        if (r2 != 0) goto L6;
        this.zzg = zzhcb.zze;
        this.zzm = 0;
        this.zzn = 0;
        this.zzo = 0;
        return;
    L6:
        zzO();
    }

    private final int zzK() {
        return (int) ((((long) (this.zzh - this.zzl)) - this.zzm) + this.zzn);
    }

    private final void zzL() throws zzhcd {
        if (this.zzf.hasNext() == false) goto L7;
        zzO();
        return;
    L7:
        throw zzhcd.zzj();
    }

    private final void zzM(byte[] r11, int r12, int r13) throws IOException {
        if (r13 > zzK()) goto L10;
        int r14 = r13;
    L5:
        if (r14 <= 0) goto L17;
        if ((this.zzo - this.zzm) != 0) goto L9;
        zzL();
    L9:
        int r0 = Math.min(r14, (int) (this.zzo - this.zzm));
        long r8 = r0;
        zzhfa.zzo(this.zzm, r11, r13 - r14, r8);
        r14 = r14 - r0;
        this.zzm += r8;
        goto L5
    L17:
        return;
    L10:
        if (r13 > 0) goto L13;
        return;
    L13:
        throw zzhcd.zzj();
    }

    private final void zzN() {
        int r0 = this.zzh + this.zzi;
        this.zzh = r0;
        int r1 = this.zzj;
        if (r0 <= r1) goto L6;
        int r2 = r0 - r1;
        this.zzi = r2;
        this.zzh = r0 - r2;
        return;
    L6:
        this.zzi = 0;
    }

    private final void zzO() {
        ByteBuffer r0 = (ByteBuffer) this.zzf.next();
        this.zzg = r0;
        this.zzl += (int) (this.zzm - this.zzn);
        long r1 = r0.position();
        this.zzm = r1;
        this.zzn = r1;
        this.zzo = this.zzg.limit();
        long r2 = zzhfa.zze(this.zzg);
        this.zzm += r2;
        this.zzn += r2;
        this.zzo += r2;
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzA(int r1) {
        this.zzj = r1;
        zzN();
    }

    public final void zzB(int r6) throws IOException {
        if (r6 >= 0) goto L4;
    L11:
        if (r6 >= 0) goto L15;
        throw zzhcd.zzf();
    L15:
        throw zzhcd.zzj();
    L4:
        if (r6 > (((this.zzh - this.zzl) - this.zzm) + this.zzn)) goto L11;
    L5:
        if (r6 <= 0) goto L10;
        if ((this.zzo - this.zzm) != 0) goto L9;
        zzL();
    L9:
        int r0 = Math.min(r6, (int) (this.zzo - this.zzm));
        r6 = r6 - r0;
        this.zzm += (long) r0;
        goto L5
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final boolean zzC() throws IOException {
        if (((((long) this.zzl) + this.zzm) - this.zzn) != this.zzh) goto L6;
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
        if (r1 >= 10) goto L34;
        if (zza() >= 0) goto L31;
        r1 = r1 + 1;
        goto L28
    L31:
        return true;
    L34:
        throw zzhcd.zze();
    }

    public final byte zza() throws IOException {
        if ((this.zzo - this.zzm) != 0) goto L5;
        zzL();
    L5:
        long r0 = this.zzm;
        this.zzm = 1 + r0;
        return zzhfa.zza(r0);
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
        return (int) ((((long) this.zzl) + this.zzm) - this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final int zze(int r2) throws zzhcd {
        if (r2 < 0) goto L10;
        int r3 = r2 + zzd();
        int r0 = this.zzj;
        if (r3 > r0) goto L8;
        this.zzj = r3;
        zzN();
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
        long r0 = this.zzo;
        long r2 = this.zzm;
        if ((r0 - r2) < 4) goto L6;
        this.zzm = 4 + r2;
        int r1 = zzhfa.zza(r2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = (zzhfa.zza(1 + r2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r4 = (zzhfa.zza(2 + r2) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r5 = (r1 | r3) | r4;
        return r5 | ((zzhfa.zza(r2 + 3) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
    L6:
        int r6 = zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r7 = (zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r8 = (zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r9 = (r6 | r7) | r8;
        return r9 | ((zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24);
    }

    public final int zzj() throws IOException {
        long r0 = this.zzm;
        if (this.zzo == r0) goto L36;
        long r4 = r0 + 1;
        byte r1 = zzhfa.zza(r0);
        if (r1 < 0) goto L10;
        this.zzm++;
        return r1;
    L10:
        if ((this.zzo - this.zzm) < 10) goto L36;
        long r6 = r4 + 1;
        int r2 = r1 ^ (zzhfa.zza(r4) << 7);
        if (r2 >= 0) goto L14;
        int r3 = r2 ^ (-128);
    L33:
        this.zzm = r6;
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
        long r1 = this.zzo;
        long r3 = this.zzm;
        if ((r1 - r3) < 8) goto L6;
        this.zzm = 8 + r3;
        long r2 = ((long) zzhfa.zza(r3)) & 255;
        long r11 = (((long) zzhfa.zza(1 + r3)) & 255) << 8;
        long r5 = (((long) zzhfa.zza(r3 + 2)) & 255) << 16;
        long r7 = (((long) zzhfa.zza(r3 + 3)) & 255) << 24;
        long r9 = (((long) zzhfa.zza(4 + r3)) & 255) << 32;
        long r10 = (((long) zzhfa.zza(r3 + 5)) & 255) << 40;
        long r12 = (((long) zzhfa.zza(r3 + 6)) & 255) << 48;
        long r4 = (((((r2 | r11) | r5) | r7) | r9) | r10) | r12;
        return r4 | ((((long) zzhfa.zza(r3 + 7)) & 255) << 56);
    L6:
        long r6 = ((long) zza()) & 255;
        long r8 = (((long) zza()) & 255) << 8;
        long r13 = (((long) zza()) & 255) << 16;
        long r14 = (((long) zza()) & 255) << 24;
        long r15 = (((long) zza()) & 255) << 32;
        long r16 = (((long) zza()) & 255) << 40;
        long r17 = (((long) zza()) & 255) << 48;
        long r18 = (((((r6 | r8) | r13) | r14) | r15) | r16) | r17;
        return r18 | ((((long) zza()) & 255) << 56);
    }

    public final long zzr() throws IOException {
        long r0 = this.zzm;
        if (this.zzo == r0) goto L44;
        long r4 = r0 + 1;
        byte r1 = zzhfa.zza(r0);
        if (r1 < 0) goto L10;
        this.zzm++;
        return r1;
    L10:
        if ((this.zzo - this.zzm) < 10) goto L44;
        long r6 = r4 + 1;
        int r2 = r1 ^ (zzhfa.zza(r4) << 7);
        if (r2 >= 0) goto L15;
        int r3 = r2 ^ (-128);
    L14:
        long r5 = r3;
    L41:
        this.zzm = r6;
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
        if (r0 <= 0) goto L9;
        long r1 = this.zzo;
        long r3 = this.zzm;
        long r10 = r0;
        if (r10 > (r1 - r3)) goto L9;
        byte[] r2 = new byte[r0];
        zzhfa.zzo(r3, r2, 0, r10);
        this.zzm += r10;
        return new zzgzy(r2);
    L9:
        if (r0 > 0) goto L11;
    L15:
        if (r0 == 0) goto L17;
        if (r0 >= 0) goto L22;
        throw zzhcd.zzf();
    L22:
        throw zzhcd.zzj();
    L17:
        return zzhac.zzb;
    L11:
        if (r0 > zzK()) goto L15;
        byte[] r4 = new byte[r0];
        zzM(r4, 0, r0);
        return new zzgzy(r4);
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzx() throws IOException {
        int r0 = zzj();
        if (r0 <= 0) goto L9;
        long r1 = this.zzo;
        long r3 = this.zzm;
        long r10 = r0;
        if (r10 > (r1 - r3)) goto L9;
        byte[] r2 = new byte[r0];
        zzhfa.zzo(r3, r2, 0, r10);
        String r4 = new String(r2, zzhcb.zzb);
        this.zzm += r10;
        return r4;
    L9:
        if (r0 > 0) goto L11;
    L15:
        if (r0 != 0) goto L18;
        return "";
    L18:
        if (r0 >= 0) goto L22;
        throw zzhcd.zzf();
    L22:
        throw zzhcd.zzj();
    L11:
        if (r0 > zzK()) goto L15;
        byte[] r5 = new byte[r0];
        zzM(r5, 0, r0);
        return new String(r5, zzhcb.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final String zzy() throws IOException {
        int r0 = zzj();
        if (r0 <= 0) goto L9;
        long r1 = this.zzo;
        long r3 = this.zzm;
        long r5 = r0;
        if (r5 > (r1 - r3)) goto L9;
        String r2 = zzhff.zzg(this.zzg, (int) (r3 - this.zzn), r0);
        this.zzm += r5;
        return r2;
    L9:
        if (r0 >= 0) goto L11;
    L15:
        if (r0 != 0) goto L18;
        return "";
    L18:
        if (r0 > 0) goto L22;
        throw zzhcd.zzf();
    L22:
        throw zzhcd.zzj();
    L11:
        if (r0 > zzK()) goto L15;
        byte[] r4 = new byte[r0];
        zzM(r4, 0, r0);
        return zzhff.zzh(r4, 0, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzham
    public final void zzz(int r2) throws zzhcd {
        if (this.zzk != r2) goto L6;
        return;
    L6:
        throw zzhcd.zzb();
    }
}
