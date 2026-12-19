package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyy implements zzgts {
    private final SecretKey zza;
    private final byte[] zzb;
    private final byte[] zzc;

    public zzgyy(byte[] r3) throws GeneralSecurityException {
        zzgzc.zza(r3.length);
        SecretKeySpec r0 = new SecretKeySpec(r3, "AES");
        this.zza = r0;
        Cipher r4 = zzb();
        r4.init(1, r0);
        byte[] r5 = zzgsz.zza(r4.doFinal(new byte[16]));
        this.zzb = r5;
        this.zzc = zzgsz.zza(r5);
    }

    private static Cipher zzb() throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        return (Cipher) zzgyn.zza.zza("AES/ECB/NoPadding");
    L7:
        throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
    }

    @Override // com.google.android.gms.internal.ads.zzgts
    public final byte[] zza(byte[] r9, int r10) throws GeneralSecurityException {
        if (r10 > 16) goto L18;
        SecretKey r1 = this.zza;
        Cipher r2 = zzb();
        r2.init(1, r1);
        int r3 = r9.length;
        int r4 = Math.max(1, (int) Math.ceil(((double) r3) / 16.0d));
        int r5 = r4 - 1;
        int r6 = r5 * 16;
        if ((r4 * 16) != r3) goto L7;
        byte[] r7 = zzgyd.zzd(r9, r6, this.zzb, 0, 16);
    L10:
        byte[] r8 = new byte[16];
        int r11 = 0;
    L11:
        if (r11 >= r5) goto L14;
        r8 = r2.doFinal(zzgyd.zzd(r8, 0, r9, r11 * 16, 16));
        r11 = r11 + 1;
        goto L11
    L14:
        return Arrays.copyOf(r2.doFinal(zzgyd.zzc(r7, r8)), r10);
    L7:
        byte[] r12 = Arrays.copyOfRange(r9, r6, r3);
        int r13 = r12.length;
        if (r13 >= 16) goto L16;
        byte[] r14 = Arrays.copyOf(r12, 16);
        r14[r13] = -128;
        r7 = zzgyd.zzc(r14, this.zzc);
        goto L10
    L16:
        throw new IllegalArgumentException("x must be smaller than a block.");
    L18:
        throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
    }
}
