package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgyf implements zzggy {
    private final zzgyx zza;
    private final zzghw zzb;
    private final int zzc;
    private final byte[] zzd;

    private zzgyf(zzgyx r1, zzghw r2, int r3, byte[] r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public static zzggy zzb(zzgiq r8) throws GeneralSecurityException {
        zzgxy r1 = new zzgxy(r8.zzd().zzd(zzghh.zza()), r8.zzb().zzd());
        String r4 = String.valueOf(r8.zzb().zzg());
        SecretKeySpec r5 = new SecretKeySpec(r8.zze().zzd(zzghh.zza()), "HMAC");
        return new zzgyf(r1, new zzgzb(new zzgza("HMAC".concat(r4), r5), r8.zzb().zze()), r8.zzb().zze(), r8.zzc().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r9, byte[] r10) throws GeneralSecurityException {
        byte[] r0 = this.zzd;
        int r1 = this.zzc;
        int r2 = r0.length;
        int r3 = r9.length;
        if (r3 < (r1 + r2)) goto L18;
        if (zzgra.zzc(r0, r9) == false) goto L16;
        byte[] r4 = this.zzd;
        byte[] r5 = Arrays.copyOfRange(r9, r4.length, r3 - this.zzc);
        byte[] r11 = Arrays.copyOfRange(r9, r3 - this.zzc, r3);
        if (r10 != null) goto L9;
        r10 = new byte[0];
    L9:
        byte[] r6 = Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) r10.length) * 8).array(), 8);
        byte[][] r7 = {r10, r5, r6};
        if (MessageDigest.isEqual(((zzgzb) this.zzb).zzc(zzgyd.zzb(r7)), r11) == false) goto L14;
        return this.zza.zza(r5);
    L14:
        throw new GeneralSecurityException("invalid MAC");
    L16:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    L18:
        throw new GeneralSecurityException("Decryption failed (ciphertext too short).");
    }
}
