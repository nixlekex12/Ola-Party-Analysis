package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgnn {
    int[] zza;
    private final int zzb;

    public zzgnn(byte[] r3, int r4) throws InvalidKeyException {
        if (r3.length != 32) goto L7;
        this.zza = zzgnj.zze(r3);
        this.zzb = r4;
        return;
    L7:
        throw new InvalidKeyException("The key length in bytes must be 32.");
    }

    abstract int zza();

    abstract int[] zzb(int[] r1, int r2);

    final ByteBuffer zzc(byte[] r5, int r6) {
        int[] r7 = zzb(zzgnj.zze(r5), r6);
        int[] r8 = (int[]) r7.clone();
        zzgnj.zzc(r8);
        int r1 = 0;
    L4:
        if (r1 >= 16) goto L6;
        r7[r1] = r7[r1] + r8[r1];
        r1 = r1 + 1;
        goto L4
    L6:
        ByteBuffer r9 = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        r9.asIntBuffer().put(r7, 0, 16);
        return r9;
    }

    public final byte[] zzd(byte[] r8, ByteBuffer r9) throws GeneralSecurityException {
        ByteBuffer r0 = ByteBuffer.allocate(r9.remaining());
        if (r8.length != zza()) goto L15;
        int r1 = r9.remaining();
        int r2 = r1 / 64;
        int r3 = 0;
    L5:
        int r4 = r2 + 1;
        if (r3 >= r4) goto L13;
        ByteBuffer r5 = zzc(r8, this.zzb + r3);
        if (r3 != (r4 - 1)) goto L10;
        zzgyd.zza(r0, r9, r5, r1 % 64);
    L11:
        r3 = r3 + 1;
        goto L5
    L10:
        zzgyd.zza(r0, r9, r5, 64);
        goto L11
    L13:
        return r0.array();
    L15:
        throw new GeneralSecurityException("The nonce length (in bytes) must be " + zza());
    }
}
