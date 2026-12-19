package com.google.android.gms.internal.ads;

import android.os.Build;
import java.security.GeneralSecurityException;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyc implements zzggy {
    private final SecretKey zza;
    private final byte[] zzb;

    private zzgyc(byte[] r3, zzgze r4) throws GeneralSecurityException {
        if (zzgoc.zza(2) == false) goto L7;
        zzgzc.zza(r3.length);
        this.zza = new SecretKeySpec(r3, "AES");
        this.zzb = r4.zzc();
        return;
    L7:
        throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
    }

    public static zzggy zzb(zzgjq r3) throws GeneralSecurityException {
        return new zzgyc(r3.zzd().zzd(zzghh.zza()), r3.zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r7, byte[] r8) throws GeneralSecurityException {
        if (r7 == null) goto L25;
        byte[] r0 = this.zzb;
        int r1 = r7.length;
        if (r1 < (r0.length + 28)) goto L23;
        if (zzgra.zzc(r0, r7) == false) goto L21;
        byte[] r3 = new byte[12];
        System.arraycopy(r7, this.zzb.length, r3, 0, 12);
        int r2 = zzgnl.zza;
        if (Objects.equals(System.getProperty("java.vendor"), "The Android Project") == true) goto L10;
        Integer r4 = null;
    L11:
        if (r4 == null) goto L13;
        r4.intValue();
    L13:
        GCMParameterSpec r5 = new GCMParameterSpec(TJ.FLAG_FORCESSE3, r3, 0, 12);
        SecretKey r6 = this.zza;
        Cipher r9 = zzgnl.zza();
        r9.init(2, r6, r5);
        if (r8 != null) goto L16;
    L18:
        int r10 = this.zzb.length;
        return r9.doFinal(r7, r10 + 12, (r1 - r10) - 12);
    L16:
        if (r8.length == 0) goto L18;
        r9.updateAAD(r8);
        goto L18
    L10:
        r4 = Integer.valueOf(Build.VERSION.SDK_INT);
        goto L11
    L21:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L23:
        throw new GeneralSecurityException("ciphertext too short");
    L25:
        throw new NullPointerException("ciphertext is null");
    }
}
