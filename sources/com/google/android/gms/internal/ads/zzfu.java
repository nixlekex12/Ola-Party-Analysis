package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfu {
    private static final char[] zza = null;
    private static final char[] zzb = null;
    private static final zzgbh zzc = null;
    private byte[] zzd;
    private int zze;
    private int zzf;

    static {
        zza = new char[]{'\r', '\n'};
        zzb = new char[]{'\n'};
        zzc = zzgbh.zzr(zzfxs.zza, zzfxs.zzc, zzfxs.zzf, zzfxs.zzd, zzfxs.zze);
    }

    public zzfu() {
        this.zzd = zzgd.zzf;
    }

    public zzfu(int r2) {
        this.zzd = new byte[r2];
        this.zzf = r2;
    }

    public zzfu(byte[] r1) {
        this.zzd = r1;
        this.zzf = r1.length;
    }

    public zzfu(byte[] r1, int r2) {
        this.zzd = r1;
        this.zzf = r2;
    }

    private final char zzN(Charset r7, char[] r8) {
        int r9 = zzO(r7);
        if (r9 == 0) goto L11;
        int r1 = r9 >> 16;
        int r2 = r8.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L11;
        char r4 = (char) r1;
        if (r8[r3] == r4) goto L8;
        r3 = r3 + 1;
        goto L5
    L8:
        this.zze += (char) r9;
        return r4;
    L11:
        return 0;
    }

    private final int zzO(Charset r5) {
        int r1 = 1;
        if (r5.equals(zzfxs.zzc) == false) goto L5;
    L6:
        int r0 = this.zzf;
        int r3 = this.zze;
        if ((r0 - r3) <= 0) goto L10;
        byte r6 = (byte) zzgdx.zza(this.zzd[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
    L23:
        return (zzgdx.zza(r6) << 16) + r1;
    L10:
        if (r5.equals(zzfxs.zzf) == false) goto L12;
    L13:
        int r2 = this.zzf;
        int r4 = this.zze;
        if ((r2 - r4) < 2) goto L18;
        byte[] r7 = this.zzd;
        char r8 = zzgdx.zzb(r7[r4], r7[r4 + 1]);
    L16:
        r6 = (byte) r8;
        r1 = 2;
    L18:
        if (r5.equals(zzfxs.zze) == false) goto L24;
        int r9 = this.zzf;
        int r10 = this.zze;
        if ((r9 - r10) < 2) goto L26;
        byte[] r11 = this.zzd;
        r8 = zzgdx.zzb(r11[r10 + 1], r11[r10]);
        goto L16
    L26:
        return 0;
    L24:
        return 0;
    L12:
        if (r5.equals(zzfxs.zzd) == false) goto L18;
    L5:
        if (r5.equals(zzfxs.zza) == false) goto L10;
        goto L6
    }

    public final String zzA(int r4, Charset r5) {
        byte[] r1 = this.zzd;
        int r2 = this.zze;
        String r0 = new String(r1, r2, r4, r5);
        this.zze = r2 + r4;
        return r0;
    }

    @Nullable
    public final Charset zzB() {
        int r0 = this.zzf;
        int r1 = this.zze;
        int r2 = r0 - r1;
        if (r2 < 3) goto L14;
        byte[] r3 = this.zzd;
        if (r3[r1] != (-17)) goto L14;
        if (r3[r1 + 1] != (-69)) goto L14;
        if (r3[r1 + 2] != (-65)) goto L14;
        this.zze = r1 + 3;
        return zzfxs.zzc;
    L14:
        if (r2 < 2) goto L26;
        byte[] r4 = this.zzd;
        byte r5 = r4[r1];
        if (r5 == (-2)) goto L18;
        if (r5 == (-1)) goto L23;
        return null;
    L23:
        if (r4[r1 + 1] != (-2)) goto L30;
        this.zze = r1 + 2;
        return zzfxs.zze;
    L30:
        return null;
    L18:
        if (r4[r1 + 1] != (-1)) goto L28;
        this.zze = r1 + 2;
        return zzfxs.zzd;
    L28:
        return null;
    L26:
        return null;
    }

    public final short zzC() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r2 + 1;
        return (short) (((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3);
    }

    public final short zzD() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r2 + 1;
        return (short) ((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (r3 << 8));
    }

    public final void zzE(int r3) {
        byte[] r0 = this.zzd;
        if (r3 <= r0.length) goto L6;
        this.zzd = Arrays.copyOf(r0, r3);
        return;
    }

    public final void zzF(zzft r3, int r4) {
        zzG(r3.zza, 0, r4);
        r3.zzk(0);
    }

    public final void zzG(byte[] r3, int r4, int r5) {
        System.arraycopy(this.zzd, this.zze, r3, r4, r5);
        this.zze += r5;
    }

    public final void zzH(int r3) {
        byte[] r0 = this.zzd;
        if (r0.length >= r3) goto L5;
        r0 = new byte[r3];
    L5:
        zzI(r0, r3);
    }

    public final void zzI(byte[] r1, int r2) {
        this.zzd = r1;
        this.zzf = r2;
        this.zze = 0;
    }

    public final void zzJ(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        zzeq.zzd(r0);
        this.zzf = r3;
        return;
    L5:
        if (r3 > this.zzd.length) goto L7;
        r0 = true;
        goto L7
    }

    public final void zzK(int r3) {
        boolean r0 = false;
        if (r3 >= 0) goto L5;
    L7:
        zzeq.zzd(r0);
        this.zze = r3;
        return;
    L5:
        if (r3 > this.zzf) goto L7;
        r0 = true;
        goto L7
    }

    public final void zzL(int r2) {
        zzK(this.zze + r2);
    }

    public final byte[] zzM() {
        return this.zzd;
    }

    public final char zza(Charset r4) {
        zzeq.zze(zzc.contains(r4), "Unsupported charset: ".concat(String.valueOf(r4)));
        return (char) (zzO(r4) >> 16);
    }

    public final int zzb() {
        return this.zzf - this.zze;
    }

    public final int zzc() {
        return this.zzd.length;
    }

    public final int zzd() {
        return this.zze;
    }

    public final int zze() {
        return this.zzf;
    }

    public final int zzf() {
        return this.zzd[this.zze] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int zzg() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r2 + 1;
        int r5 = r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4 + 1;
        int r7 = r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r6 + 1;
        return (r0[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((r3 << 24) | (r5 << 16)) | (r7 << 8));
    }

    public final int zzh() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r2 + 1;
        int r5 = r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r4 + 1;
        return (r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((r3 << 24) >> 8) | (r5 << 8));
    }

    public final int zzi() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r2 + 1;
        int r5 = r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4 + 1;
        int r7 = r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r6 + 1;
        int r8 = (r0[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        return r8 | ((r3 | (r5 << 8)) | (r7 << 16));
    }

    public final int zzj() {
        int r0 = zzi();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r0);
    }

    public final int zzk() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r2 + 1;
        return ((r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r3;
    }

    public final int zzl() {
        int r0 = zzm() << 21;
        int r1 = zzm() << 14;
        int r2 = r0 | r1;
        return (r2 | (zzm() << 7)) | zzm();
    }

    public final int zzm() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        this.zze = r1 + 1;
        return r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int zzn() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = (r2 + 1) + 2;
        return r4 | (r3 << 8);
    }

    public final int zzo() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r2 + 1;
        int r5 = r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r4 + 1;
        return (r0[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r3 << 16) | (r5 << 8));
    }

    public final int zzp() {
        int r0 = zzg();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r0);
    }

    public final int zzq() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        int r3 = r0[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.zze = r2 + 1;
        return (r0[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (r3 << 8);
    }

    public final long zzr() {
        byte[] r1 = this.zzd;
        int r2 = this.zze;
        int r3 = r2 + 1;
        long r4 = r1[r2];
        int r5 = r3 + 1;
        long r6 = r1[r3];
        int r7 = r5 + 1;
        long r8 = r1[r5];
        int r9 = r7 + 1;
        long r10 = r1[r7];
        int r11 = r9 + 1;
        long r12 = r1[r9];
        int r13 = r11 + 1;
        long r14 = r1[r11];
        int r15 = r13 + 1;
        long r16 = r1[r13];
        this.zze = r15 + 1;
        long r17 = r1[r15];
        return ((r17 & 255) << 56) | (((r16 & 255) << 48) | ((((((r4 & 255) | ((r6 & 255) << 8)) | ((r8 & 255) << 16)) | ((r10 & 255) << 24)) | ((r12 & 255) << 32)) | ((r14 & 255) << 40)));
    }

    public final long zzs() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        long r3 = r0[r1];
        int r4 = r2 + 1;
        long r5 = r0[r2];
        int r6 = r4 + 1;
        long r7 = r0[r4];
        this.zze = r6 + 1;
        return ((((long) r0[r6]) & 255) << 24) | (((r3 & 255) | ((r5 & 255) << 8)) | ((r7 & 255) << 16));
    }

    public final long zzt() {
        byte[] r1 = this.zzd;
        int r2 = this.zze;
        int r3 = r2 + 1;
        long r4 = r1[r2];
        int r5 = r3 + 1;
        long r6 = r1[r3];
        int r7 = r5 + 1;
        long r8 = r1[r5];
        int r9 = r7 + 1;
        long r10 = r1[r7];
        int r11 = r9 + 1;
        long r12 = r1[r9];
        int r13 = r11 + 1;
        long r14 = r1[r11];
        int r15 = r13 + 1;
        long r16 = r1[r13];
        this.zze = r15 + 1;
        return (r1[r15] & 255) | ((((((((r4 & 255) << 56) | ((r6 & 255) << 48)) | ((r8 & 255) << 40)) | ((r10 & 255) << 32)) | ((r12 & 255) << 24)) | ((r14 & 255) << 16)) | ((r16 & 255) << 8));
    }

    public final long zzu() {
        byte[] r0 = this.zzd;
        int r1 = this.zze;
        int r2 = r1 + 1;
        long r3 = r0[r1];
        int r4 = r2 + 1;
        long r5 = r0[r2];
        int r6 = r4 + 1;
        long r7 = r0[r4];
        this.zze = r6 + 1;
        return (r0[r6] & 255) | ((((r3 & 255) << 24) | ((r5 & 255) << 16)) | ((r7 & 255) << 8));
    }

    public final long zzv() {
        long r0 = zzt();
        if (r0 < 0) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Top bit not zero: " + r0);
    }

    public final long zzw() {
        long r0 = this.zzd[this.zze];
        int r3 = 7;
    L3:
        int r5 = 0;
        int r6 = 1;
        if (r3 < 0) goto L12;
        int r7 = 1 << r3;
        if ((((long) r7) & r0) == 0) goto L7;
        r3 = r3 - 1;
        goto L3
    L7:
        if (r3 >= 6) goto L9;
        r0 = r0 & ((long) (r7 - 1));
        r5 = 7 - r3;
        goto L12
    L9:
        if (r3 != 7) goto L12;
        r5 = 1;
    L12:
        if (r5 == 0) goto L22;
    L13:
        if (r6 >= r5) goto L19;
        byte r2 = this.zzd[this.zze + r6];
        if ((r2 & 192) != 128) goto L18;
        r0 = (r0 << 6) | ((long) (r2 & Utf8.REPLACEMENT_BYTE));
        r6 = r6 + 1;
        goto L13
    L18:
        throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + r0);
    L19:
        this.zze += r5;
        return r0;
    L22:
        throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + r0);
    }

    @Nullable
    public final String zzx(char r4) {
        int r5 = this.zzf;
        int r0 = this.zze;
        if ((r5 - r0) != 0) goto L5;
        return null;
    L5:
        if (r0 >= this.zzf) goto L9;
        if (this.zzd[r0] == 0) goto L9;
        r0 = r0 + 1;
    L9:
        byte[] r6 = this.zzd;
        int r1 = this.zze;
        String r7 = zzgd.zzB(r6, r1, r0 - r1);
        this.zze = r0;
        if (r0 >= this.zzf) goto L12;
        this.zze = r0 + 1;
    L12:
        return r7;
    }

    @Nullable
    public final String zzy(Charset r6) {
        zzeq.zze(zzc.contains(r6), "Unsupported charset: ".concat(String.valueOf(r6)));
        if ((this.zzf - this.zze) != 0) goto L6;
        return null;
    L6:
        Charset r0 = zzfxs.zza;
        if (r6.equals(r0) == true) goto L9;
        zzB();
    L9:
        int r3 = 2;
        if (r6.equals(zzfxs.zzc) == false) goto L12;
    L23:
        r3 = 1;
    L24:
        int r1 = this.zze;
    L25:
        int r2 = this.zzf;
        if (r1 >= (r2 - (r3 - 1))) goto L49;
        if (r6.equals(zzfxs.zzc) == true) goto L32;
        if (r6.equals(zzfxs.zza) == true) goto L32;
    L34:
        if (r6.equals(zzfxs.zzf) == false) goto L36;
    L37:
        byte[] r4 = this.zzd;
        if (r4[r1] == 0) goto L40;
    L42:
        if (r6.equals(zzfxs.zze) == false) goto L48;
        byte[] r5 = this.zzd;
        if (r5[r1 + 1] != 0) goto L48;
        if (zzgd.zzM(r5[r1]) == false) goto L48;
    L50:
        String r7 = zzA(r1 - this.zze, r6);
        if (this.zze != this.zzf) goto L53;
    L55:
        return r7;
    L53:
        if (zzN(r6, zza) != '\r') goto L55;
        zzN(r6, zzb);
    L48:
        r1 = r1 + r3;
        goto L25
    L40:
        if (zzgd.zzM(r4[r1 + 1]) == true) goto L50;
    L36:
        if (r6.equals(zzfxs.zzd) == false) goto L42;
    L32:
        if (zzgd.zzM(this.zzd[r1]) == true) goto L50;
    L49:
        r1 = r2;
        goto L50
    L12:
        if (r6.equals(r0) == true) goto L23;
        if (r6.equals(zzfxs.zzf) == true) goto L24;
        if (r6.equals(zzfxs.zze) == true) goto L24;
        if (r6.equals(zzfxs.zzd) == true) goto L24;
        throw new IllegalArgumentException("Unsupported charset: ".concat(String.valueOf(r6)));
    }

    public final String zzz(int r4) {
        if (r4 != 0) goto L5;
        return "";
    L5:
        int r0 = this.zze;
        int r1 = (r0 + r4) - 1;
        if (r1 < this.zzf) goto L8;
    L10:
        int r2 = r4;
    L11:
        String r3 = zzgd.zzB(this.zzd, r0, r2);
        this.zze += r4;
        return r3;
    L8:
        if (this.zzd[r1] != 0) goto L10;
        r2 = r4 - 1;
        goto L11
    }
}
