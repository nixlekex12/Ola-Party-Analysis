package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgob implements zzggy {
    private static final byte[] zza = null;
    private static final byte[] zzb = null;
    private static final byte[] zzc = null;
    private static final byte[] zzd = null;
    private static final byte[] zze = null;
    private static final ThreadLocal zzf = null;
    private final SecretKey zzg;
    private final byte[] zzh;

    static {
        zza = zzgyw.zza("7a806c");
        zzb = zzgyw.zza("46bb91c3c5");
        zzc = zzgyw.zza("36864200e0eaf5284d884a0e77d31646");
        zzd = zzgyw.zza("bae8e37fc83441b16034566b");
        zze = zzgyw.zza("af60eb711bd85bc1e4d3e0a462e074eea428a8");
        zzf = new zzgoa();
    }

    private zzgob(byte[] r2, byte[] r3) throws GeneralSecurityException {
        this.zzh = r3;
        zzgzc.zza(r2.length);
        this.zzg = new SecretKeySpec(r2, "AES");
    }

    public static zzggy zzb(zzgkd r3) throws GeneralSecurityException {
        return new zzgob(r3.zzd().zzd(zzghh.zza()), r3.zzc().zzc());
    }

    static /* bridge */ /* synthetic */ boolean zzc(Cipher r0) {
        return zze(r0);
    }

    private static AlgorithmParameterSpec zzd(byte[] r2, int r3, int r4) throws GeneralSecurityException {
        return new GCMParameterSpec(TJ.FLAG_FORCESSE3, r2, 0, r4);
    }

    private static boolean zze(Cipher r6) {
        byte[] r1 = zzd;     // Catch: GeneralSecurityException -> L5
        AlgorithmParameterSpec r2 = zzd(r1, 0, r1.length);     // Catch: GeneralSecurityException -> L5
        r6.init(2, new SecretKeySpec(zzc, "AES"), r2);     // Catch: GeneralSecurityException -> L5
        r6.updateAAD(zzb);     // Catch: GeneralSecurityException -> L5
        byte[] r3 = zze;     // Catch: GeneralSecurityException -> L5
        return MessageDigest.isEqual(r6.doFinal(r3, 0, r3.length), zza);
    L5:
        return false;
    }

    private final byte[] zzf(byte[] r7, byte[] r8) throws GeneralSecurityException {
        Cipher r0 = (Cipher) zzf.get();
        if (r0 == null) goto L16;
        int r1 = r7.length;
        if (r1 < 28) goto L14;
        r0.init(2, this.zzg, zzd(r7, 0, 12));
        if (r8 == null) goto L12;
        if (r8.length == 0) goto L12;
        r0.updateAAD(r8);
    L12:
        return r0.doFinal(r7, 12, r1 - 12);
    L14:
        throw new GeneralSecurityException("ciphertext too short");
    L16:
        throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.");
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r3, byte[] r4) throws GeneralSecurityException {
        byte[] r0 = this.zzh;
        if (r0.length != 0) goto L7;
        return zzf(r3, r4);
    L7:
        if (zzgra.zzc(r0, r3) == false) goto L11;
        byte[] r1 = this.zzh;
        int r2 = r3.length;
        return zzf(Arrays.copyOfRange(r3, r1.length, r2), r4);
    L11:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
