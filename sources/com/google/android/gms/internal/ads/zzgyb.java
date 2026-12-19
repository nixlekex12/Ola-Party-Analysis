package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyb implements zzggy {
    private static final ThreadLocal zza = null;
    private static final ThreadLocal zzb = null;
    private final byte[] zzc;
    private final byte[] zzd;
    private final byte[] zze;
    private final SecretKeySpec zzf;
    private final int zzg;

    static {
        zza = new zzgxz();
        zzb = new zzgya();
    }

    private zzgyb(byte[] r4, int r5, byte[] r6) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L13;
        if (r5 == 12) goto L10;
        if (r5 == 16) goto L10;
        throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
    L10:
        this.zzg = r5;
        zzgzc.zza(r4.length);
        SecretKeySpec r7 = new SecretKeySpec(r4, "AES");
        this.zzf = r7;
        Cipher r8 = (Cipher) zza.get();
        r8.init(1, r7);
        byte[] r9 = zzc(r8.doFinal(new byte[16]));
        this.zzc = r9;
        this.zzd = zzc(r9);
        this.zze = r6;
        return;
    L13:
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    public static zzggy zzb(zzgje r3) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        return new zzgyb(r3.zzd().zzd(zzghh.zza()), r3.zzb().zzb(), r3.zzc().zzc());
    L7:
        throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
    }

    private static byte[] zzc(byte[] r6) {
        byte[] r0 = new byte[16];
        int r2 = 0;
    L4:
        if (r2 >= 15) goto L6;
        byte r3 = r6[r2];
        int r4 = r2 + 1;
        r0[r2] = (byte) (((r3 + r3) ^ ((r6[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >>> 7)) & 255);
        r2 = r4;
        goto L4
    L6:
        byte r5 = r6[15];
        int r7 = (r6[0] >> 7) & 135;
        r0[15] = (byte) (r7 ^ (r5 + r5));
        return r0;
    }

    private final byte[] zzd(Cipher r7, int r8, byte[] r9, int r10, int r11) throws IllegalBlockSizeException, BadPaddingException {
        byte[] r1 = new byte[16];
        r1[15] = (byte) r8;
        if (r11 == 0) goto L5;
        byte[] r12 = r7.doFinal(r1);
        int r2 = 0;
        int r3 = 0;
    L8:
        if ((r11 - r3) <= 16) goto L13;
        int r4 = 0;
    L10:
        if (r4 >= 16) goto L12;
        byte r5 = r12[r4];
        r12[r4] = (byte) (r9[(r10 + r3) + r4] ^ r5);
        r4 = r4 + 1;
        goto L10
    L12:
        r12 = r7.doFinal(r12);
        r3 = r3 + 16;
        goto L8
    L13:
        byte[] r13 = Arrays.copyOfRange(r9, r3 + r10, r10 + r11);
        if (r13.length != 16) goto L16;
        byte[] r14 = zzf(r13, this.zzc);
    L22:
        return r7.doFinal(zzf(r12, r14));
    L16:
        byte[] r15 = Arrays.copyOf(this.zzd, 16);
    L17:
        int r16 = r13.length;
        if (r2 >= r16) goto L20;
        r15[r2] = (byte) (r15[r2] ^ r13[r2]);
        r2 = r2 + 1;
        goto L17
    L20:
        r15[r16] = (byte) (r15[r16] ^ 128);
        r14 = r15;
        goto L22
    L5:
        return r7.doFinal(zzf(r1, this.zzc));
    }

    private final byte[] zze(byte[] r14, byte[] r15) throws GeneralSecurityException {
        int r0 = r14.length;
        int r1 = (r0 - this.zzg) - 16;
        if (r1 < 0) goto L17;
        Cipher r9 = (Cipher) zza.get();
        r9.init(1, this.zzf);
        byte[] r11 = zzd(r9, 0, r14, 0, this.zzg);
        int r12 = 0;
        if (r15 != null) goto L7;
        r15 = new byte[0];
    L7:
        byte[] r6 = r15;
        byte[] r16 = zzd(r9, 1, r6, 0, r6.length);
        byte[] r2 = zzd(r9, 2, r14, this.zzg, r1);
        int r3 = r0 - 16;
        byte r4 = 0;
    L9:
        if (r12 >= 16) goto L11;
        r4 = (byte) (r4 | (((r14[r3 + r12] ^ r16[r12]) ^ r11[r12]) ^ r2[r12]));
        r12 = r12 + 1;
        goto L9
    L11:
        if (r4 != 0) goto L15;
        Cipher r17 = (Cipher) zzb.get();
        r17.init(1, this.zzf, new IvParameterSpec(r11));
        return r17.doFinal(r14, this.zzg, r1);
    L15:
        throw new AEADBadTagException("tag mismatch");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    }

    private static byte[] zzf(byte[] r5, byte[] r6) {
        int r0 = r5.length;
        byte[] r1 = new byte[r0];
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1[r2] = (byte) (r5[r2] ^ r6[r2]);
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r3, byte[] r4) throws GeneralSecurityException {
        byte[] r0 = this.zze;
        if (r0.length != 0) goto L7;
        return zze(r3, r4);
    L7:
        if (zzgra.zzc(r0, r3) == false) goto L11;
        byte[] r1 = this.zze;
        int r2 = r3.length;
        return zze(Arrays.copyOfRange(r3, r1.length, r2), r4);
    L11:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
