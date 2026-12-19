package com.google.android.gms.internal.ads;

import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnm extends zzgnn {
    public zzgnm(byte[] r1, int r2) throws InvalidKeyException {
        super(r1, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgnn
    public final int zza() {
        return 12;
    }

    @Override // com.google.android.gms.internal.ads.zzgnn
    public final int[] zzb(int[] r5, int r6) {
        int r0 = r5.length;
        if (r0 != 3) goto L7;
        int[] r1 = new int[16];
        zzgnj.zzb(r1, this.zza);
        r1[12] = r6;
        System.arraycopy(r5, 0, r1, 13, 3);
        return r1;
    L7:
        throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(r0 * 32)}));
    }
}
