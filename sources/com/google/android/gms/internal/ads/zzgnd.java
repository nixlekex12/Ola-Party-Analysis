package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import javax.annotation.Nullable;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnd implements zzggy {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private static final byte[] zzc = null;
    private static final ThreadLocal zzd = null;
    private final SecretKey zze;
    private final byte[] zzf;

    static {
        zza = zzgyw.zza("808182838485868788898a8b8c8d8e8f909192939495969798999a9b9c9d9e9f");
        zzb = zzgyw.zza("070000004041424344454647");
        zzc = zzgyw.zza("a0784d7a4716f3feb4f64e7f4b39bf04");
        zzd = new zzgnc();
    }

    private zzgnd(byte[] r3, byte[] r4) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L15;
        if (zze() == false) goto L13;
        if (r3.length != 32) goto L11;
        this.zze = new SecretKeySpec(r3, "ChaCha20");
        this.zzf = r4;
        return;
    L11:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    L13:
        throw new GeneralSecurityException("JCE does not support algorithm: ChaCha20-Poly1305");
    L15:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    public static zzggy zzb(zzgkn r3) throws GeneralSecurityException {
        return new zzgnd(r3.zzd().zzd(zzghh.zza()), r3.zzc().zzc());
    }

    @Nullable
    static Cipher zzc() {
        return (Cipher) zzd.get();
    }

    static /* bridge */ /* synthetic */ boolean zzd(Cipher r0) {
        return zzf(r0);
    }

    public static boolean zze() {
        if (zzd.get() == null) goto L6;
        return true;
    L6:
        return false;
    }

    private static boolean zzf(Cipher r7) {
        IvParameterSpec r2 = new IvParameterSpec(zzb);     // Catch: GeneralSecurityException -> L11
        byte[] r4 = zza;     // Catch: GeneralSecurityException -> L11
        r7.init(2, new SecretKeySpec(r4, "ChaCha20"), r2);     // Catch: GeneralSecurityException -> L11
        byte[] r3 = zzc;     // Catch: GeneralSecurityException -> L11
        if (r7.doFinal(r3).length == 0) goto L6;
        return false;
    L6:
        r7.init(2, new SecretKeySpec(r4, "ChaCha20"), r2);     // Catch: GeneralSecurityException -> L11
        if (r7.doFinal(r3).length == 0) goto L9;
        return false;
    L9:
        return true;
    L11:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r6, byte[] r7) throws GeneralSecurityException {
        if (r6 == null) goto L19;
        byte[] r0 = this.zzf;
        int r1 = r6.length;
        if (r1 < (r0.length + 28)) goto L17;
        if (zzgra.zzc(r0, r6) == false) goto L15;
        byte[] r3 = new byte[12];
        System.arraycopy(r6, this.zzf.length, r3, 0, 12);
        IvParameterSpec r2 = new IvParameterSpec(r3);
        Cipher r4 = (Cipher) zzd.get();
        r4.init(2, this.zze, r2);
        if (r7 != null) goto L10;
    L12:
        int r8 = this.zzf.length;
        return r4.doFinal(r6, r8 + 12, (r1 - r8) - 12);
    L10:
        if (r7.length == 0) goto L12;
        r4.updateAAD(r7);
        goto L12
    L15:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L17:
        throw new GeneralSecurityException("ciphertext too short");
    L19:
        throw new NullPointerException("ciphertext is null");
    }
}
