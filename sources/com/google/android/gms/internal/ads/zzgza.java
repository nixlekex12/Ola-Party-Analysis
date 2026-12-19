package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgza implements zzgts {
    private final ThreadLocal zza;
    private final String zzb;
    private final Key zzc;
    private final int zzd;

    public zzgza(String r6, Key r7) throws GeneralSecurityException {
        zzgyz r0 = new zzgyz(this);
        this.zza = r0;
        if (zzgoc.zza(2) == false) goto L42;
        this.zzb = r6;
        this.zzc = r7;
        if (r7.getEncoded().length < 16) goto L40;
        switch(r6.hashCode()) {
            case -1823053428: goto L22;
            case 392315023: goto L19;
            case 392315118: goto L16;
            case 392316170: goto L13;
            case 392317873: goto L10;
            default: goto L24;
        };
    L24:
        byte r8 = -1;
    L25:
        if (r8 == 0) goto L36;
        if (r8 == 1) goto L35;
        if (r8 == 2) goto L34;
        if (r8 == 3) goto L33;
        if (r8 != 4) goto L32;
        int r9 = 64;
    L37:
        this.zzd = r9;
        r0.get();
        return;
    L32:
        throw new NoSuchAlgorithmException("unknown Hmac algorithm: ".concat(r6));
    L33:
        r9 = 48;
        goto L37
    L34:
        r9 = 32;
        goto L37
    L35:
        r9 = 28;
        goto L37
    L36:
        r9 = 20;
        goto L37
    L10:
        if (r6.equals("HMACSHA512") == false) goto L24;
        r8 = 4;
        goto L25
    L13:
        if (r6.equals("HMACSHA384") == false) goto L24;
        r8 = 3;
        goto L25
    L16:
        if (r6.equals("HMACSHA256") == false) goto L24;
        r8 = 2;
        goto L25
    L19:
        if (r6.equals("HMACSHA224") == false) goto L24;
        r8 = 1;
        goto L25
    L22:
        if (r6.equals("HMACSHA1") == false) goto L24;
        r8 = 0;
        goto L25
    L40:
        throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
    L42:
        throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
    }

    static /* bridge */ /* synthetic */ String zzb(zzgza r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Key zzc(zzgza r0) {
        return r0.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgts
    public final byte[] zza(byte[] r2, int r3) throws GeneralSecurityException {
        if (r3 > this.zzd) goto L7;
        ((Mac) this.zza.get()).update(r2);
        return Arrays.copyOf(((Mac) this.zza.get()).doFinal(), r3);
    L7:
        throw new InvalidAlgorithmParameterException("tag size too big");
    }
}
