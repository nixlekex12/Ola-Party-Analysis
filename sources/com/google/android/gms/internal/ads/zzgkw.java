package com.google.android.gms.internal.ads;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkw implements zzggy {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = null;
    private static final Set zzc = null;
    private final String zzd;
    private final zzghx zze;
    private final zzggy zzf;

    static {
        zzb = new byte[0];
        HashSet r0 = new HashSet();
        r0.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        r0.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        r0.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        r0.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        r0.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        r0.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzc = Collections.unmodifiableSet(r0);
    }

    @Deprecated
    zzgkw(zzgwm r3, zzggy r4) throws GeneralSecurityException {
        if (zzc.contains(r3.zzi()) == false) goto L7;
        this.zzd = r3.zzi();
        zzgwl r5 = zzgwm.zzc(r3);
        r5.zza(zzgxn.zzd);
        this.zze = zzgie.zza(((zzgwm) r5.zzbn()).zzaV());
        this.zzf = r4;
        return;
    L7:
        throw new IllegalArgumentException("Unsupported DEK key type: " + r3.zzi() + ". Only Tink AEAD key types are supported.");
    }

    @Override // com.google.android.gms.internal.ads.zzggy
    public final byte[] zza(byte[] r7, byte[] r8) throws GeneralSecurityException {
        ByteBuffer r1 = ByteBuffer.wrap(r7);     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        int r2 = r1.getInt();     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        if (r2 <= 0) goto L10;
        if (r2 > (r7.length - 4)) goto L10;
        byte[] r9 = new byte[r2];     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        r1.get(r9, 0, r2);     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        byte[] r3 = new byte[r1.remaining()];     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        r1.get(r3, 0, r1.remaining());     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        byte[] r10 = this.zzf.zza(r9, zzb);     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        String r4 = this.zzd;     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        zzhac r5 = zzhac.zzb;     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
        return ((zzggy) zzgpi.zza().zzc(zzgpl.zzc().zza(zzgql.zza(r4, zzhac.zzv(r10, 0, r10.length), zzgwg.zzb, zzgxn.zzd, null), zzghh.zza()), zzggy.class)).zza(r3, r8);
    L10:
        throw new GeneralSecurityException("invalid ciphertext");     // Catch: NegativeArraySizeException -> L11 BufferUnderflowException -> L13 Throwable -> L15
    L15:
        e = move-exception;
        throw new GeneralSecurityException("invalid ciphertext", e);
    }
}
