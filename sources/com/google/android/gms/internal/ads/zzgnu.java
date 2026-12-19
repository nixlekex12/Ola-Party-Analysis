package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnu implements zzggy {
    private final byte[] zza;
    private final byte[] zzb;

    private zzgnu(byte[] r3, byte[] r4) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L15;
        if (zzc() == false) goto L13;
        if (r3.length != 32) goto L11;
        this.zza = r3;
        this.zzb = r4;
        return;
    L11:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L13:
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    L15:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static zzggy zzb(zzgmb r3) throws GeneralSecurityException {
        return new zzgnu(r3.zzd().zzd(zzghh.zza()), r3.zzc().zzc());
    }

    public static boolean zzc() {
        if (zzgnd.zzc() == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r9, byte[] r10) throws GeneralSecurityException {
        if (r9 == null) goto L19;
        byte[] r0 = this.zzb;
        int r1 = r9.length;
        if (r1 < (r0.length + 40)) goto L17;
        if (zzgra.zzc(r0, r9) == false) goto L15;
        byte[] r3 = new byte[24];
        System.arraycopy(r9, this.zzb.length, r3, 0, 24);
        int[] r2 = zzgnj.zzd(zzgnj.zze(this.zza), zzgnj.zze(r3));
        ByteBuffer r4 = ByteBuffer.allocate(r2.length * 4).order(ByteOrder.LITTLE_ENDIAN);
        r4.asIntBuffer().put(r2);
        SecretKeySpec r5 = new SecretKeySpec(r4.array(), "ChaCha20");
        byte[] r6 = new byte[12];
        System.arraycopy(r3, 16, r6, 4, 8);
        IvParameterSpec r7 = new IvParameterSpec(r6);
        Cipher r8 = zzgnd.zzc();
        r8.init(2, r5, r7);
        if (r10 != null) goto L10;
    L12:
        int r11 = this.zzb.length;
        return r8.doFinal(r9, r11 + 24, (r1 - r11) - 24);
    L10:
        if (r10.length == 0) goto L12;
        r8.updateAAD(r10);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }
}
