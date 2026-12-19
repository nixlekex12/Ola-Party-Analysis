package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import javax.crypto.AEADBadTagException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgnp {
    private final zzgnn zza;
    private final zzgnn zzb;

    public zzgnp(byte[] r3) throws GeneralSecurityException {
        if (zzgoc.zza(1) == false) goto L7;
        this.zza = zza(r3, 1);
        this.zzb = zza(r3, 0);
        return;
    L7:
        throw new GeneralSecurityException("Can not use ChaCha20Poly1305 in FIPS-mode.");
    }

    abstract zzgnn zza(byte[] r1, int r2) throws InvalidKeyException;

    public final byte[] zzb(ByteBuffer r10, byte[] r11, byte[] r12) throws GeneralSecurityException {
        if (r10.remaining() < 16) goto L25;
        int r0 = r10.position();
        byte[] r1 = new byte[16];
        r10.position(r10.limit() - 16);
        r10.get(r1);
        r10.position(r0);
        r10.limit(r10.limit() - 16);
        if (r12 != null) goto L26;
        r12 = new byte[0];
    L26:
        byte[] r3 = new byte[32];     // Catch: GeneralSecurityException -> L21
        this.zzb.zzc(r11, 0).get(r3);     // Catch: GeneralSecurityException -> L21
        int r2 = r12.length;     // Catch: GeneralSecurityException -> L21
        int r4 = r2 & 15;     // Catch: GeneralSecurityException -> L21
        if (r4 != 0) goto L10;
        int r5 = r2;
    L11:
        int r6 = r10.remaining();     // Catch: GeneralSecurityException -> L21
        int r7 = r6 % 16;     // Catch: GeneralSecurityException -> L21
        if (r7 != 0) goto L14;
        int r8 = r6;
    L15:
        int r9 = r8 + r5;     // Catch: GeneralSecurityException -> L21
        ByteBuffer r13 = ByteBuffer.allocate(r9 + 16).order(ByteOrder.LITTLE_ENDIAN);     // Catch: GeneralSecurityException -> L21
        r13.put(r12);     // Catch: GeneralSecurityException -> L21
        r13.position(r5);     // Catch: GeneralSecurityException -> L21
        r13.put(r10);     // Catch: GeneralSecurityException -> L21
        r13.position(r9);     // Catch: GeneralSecurityException -> L21
        r13.putLong(r2);     // Catch: GeneralSecurityException -> L21
        r13.putLong(r6);     // Catch: GeneralSecurityException -> L21
        if (MessageDigest.isEqual(zzgnt.zza(r3, r13.array()), r1) == false) goto L20;
        r10.position(r0);
        return this.zza.zzd(r11, r10);
    L20:
        throw new GeneralSecurityException("invalid MAC");     // Catch: GeneralSecurityException -> L21
    L14:
        r8 = (r6 + 16) - r7;     // Catch: GeneralSecurityException -> L21
        goto L15
    L10:
        r5 = (r2 + 16) - r4;     // Catch: GeneralSecurityException -> L21
    L21:
        e = move-exception;
        throw new AEADBadTagException(e.toString());
    L25:
        throw new GeneralSecurityException("ciphertext too short");
    }
}
