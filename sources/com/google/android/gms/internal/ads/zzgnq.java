package com.google.android.gms.internal.ads;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnq extends zzgnn {
    public zzgnq(byte[] r1, int r2) throws InvalidKeyException {
        super(r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgnn
    final int zza() {
        return 24;
    }

    @Override // com.google.android.gms.internal.ads.zzgnn
    final int[] zzb(int[] r4, int r5) {
        int r0 = r4.length;
        if (r0 != 6) goto L7;
        int[] r1 = new int[16];
        zzgnj.zzb(r1, zzgnj.zzd(this.zza, r4));
        r1[12] = r5;
        r1[13] = 0;
        r1[14] = r4[4];
        r1[15] = r4[5];
        return r1;
    L7:
        throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(r0 * 32)}));
    }
}
