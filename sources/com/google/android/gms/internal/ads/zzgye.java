package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgye implements zzggy {
    private final zzgno zza;
    private final byte[] zzb;

    private zzgye(byte[] r2, byte[] r3) throws GeneralSecurityException {
        this.zza = new zzgno(r2);
        this.zzb = r3;
    }

    public static zzggy zzb(zzgkn r3) throws GeneralSecurityException {
        return new zzgye(r3.zzd().zzd(zzghh.zza()), r3.zzc().zzc());
    }

    private final byte[] zzc(byte[] r4, byte[] r5) throws GeneralSecurityException {
        int r0 = r4.length;
        if (r0 < 28) goto L7;
        byte[] r2 = Arrays.copyOf(r4, 12);
        return this.zza.zzb(ByteBuffer.wrap(r4, 12, r0 - 12), r2, r5);
    L7:
        throw new GeneralSecurityException("ciphertext too short");
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r3, byte[] r4) throws GeneralSecurityException {
        byte[] r0 = this.zzb;
        if (r0.length != 0) goto L7;
        return zzc(r3, r4);
    L7:
        if (zzgra.zzc(r0, r3) == false) goto L11;
        byte[] r1 = this.zzb;
        int r2 = r3.length;
        return zzc(Arrays.copyOfRange(r3, r1.length, r2), r4);
    L11:
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }
}
