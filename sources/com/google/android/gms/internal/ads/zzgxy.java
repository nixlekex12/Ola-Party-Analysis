package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgxy implements zzgyx {
    private static final ThreadLocal zza = null;
    private final SecretKeySpec zzb;
    private final int zzc;
    private final int zzd;

    static {
        zza = new zzgxx();
    }

    public zzgxy(byte[] r3, int r4) throws GeneralSecurityException {
        if (zzgoc.zza(2) == false) goto L11;
        zzgzc.zza(r3.length);
        this.zzb = new SecretKeySpec(r3, "AES");
        int r5 = ((Cipher) zza.get()).getBlockSize();
        this.zzd = r5;
        if (r4 > r5) goto L9;
        this.zzc = r4;
        return;
    L9:
        throw new GeneralSecurityException("invalid IV size");
    L11:
        throw new GeneralSecurityException("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    public final byte[] zza(byte[] r11) throws GeneralSecurityException {
        int r0 = r11.length;
        int r1 = this.zzc;
        if (r0 < r1) goto L10;
        byte[] r2 = new byte[r1];
        System.arraycopy(r11, 0, r2, 0, r1);
        int r6 = this.zzc;
        int r3 = r0 - r6;
        byte[] r4 = new byte[r3];
        Cipher r5 = (Cipher) zza.get();
        int r7 = this.zzd;
        byte[] r8 = new byte[r7];
        System.arraycopy(r2, 0, r8, 0, this.zzc);
        IvParameterSpec r9 = new IvParameterSpec(r8);
        r5.init(2, this.zzb, r9);
        if (r5.doFinal(r11, r6, r3, r4, 0) != r3) goto L8;
        return r4;
    L8:
        throw new GeneralSecurityException("stored output's length does not match input's length");
    L10:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
