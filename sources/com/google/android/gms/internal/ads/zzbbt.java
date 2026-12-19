package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbbt extends zzbbo {
    private MessageDigest zzb;

    public zzbbt() {
    }

    @Override // com.google.android.gms.internal.ads.zzbbo
    public final byte[] zzb(String r9) {
        String[] r10 = r9.split(" ");
        int r0 = r10.length;
        int r1 = 4;
        if (r0 != 1) goto L6;
        int r11 = zzbbs.zza(r10[0]);
        ByteBuffer r2 = ByteBuffer.allocate(4);
        r2.order(ByteOrder.LITTLE_ENDIAN);
        r2.putInt(r11);
        byte[] r12 = r2.array();
    L16:
        this.zzb = zza();
        Object r3 = this.zza;
        monitor-enter(r3);
        MessageDigest r4 = this.zzb;     // Catch: Throwable -> L30
        if (r4 != null) goto L23;
        byte[] r13 = new byte[0];     // Catch: Throwable -> L30
        monitor-exit(r3);     // Catch: Throwable -> L30
        return r13;
    L23:
        r4.reset();     // Catch: Throwable -> L30
        this.zzb.update(r12);     // Catch: Throwable -> L30
        byte[] r14 = this.zzb.digest();     // Catch: Throwable -> L30
        int r5 = r14.length;     // Catch: Throwable -> L30
        if (r5 > 4) goto L27;
        r1 = r5;
    L27:
        byte[] r6 = new byte[r1];     // Catch: Throwable -> L30
        System.arraycopy(r14, 0, r6, 0, r1);     // Catch: Throwable -> L30
        monitor-exit(r3);     // Catch: Throwable -> L30
        return r6;
    L30:
        th = move-exception;
        throw th;
    L6:
        if (r0 >= 5) goto L11;
        byte[] r7 = new byte[r0 + r0];
        int r8 = 0;
    L9:
        if (r8 >= r10.length) goto L15;
        int r15 = zzbbs.zza(r10[r8]);
        char r16 = (char) r15;
        int r17 = (r15 >> 16) ^ r16;
        byte r18 = (byte) r17;
        int r19 = r8 + r8;
        r7[r19] = r18;
        int r20 = r19 + 1;
        r7[r20] = (byte) (r17 >> 8);
        r8 = r8 + 1;
    L15:
        r12 = r7;
        goto L16
    L11:
        r7 = new byte[r0];
        int r21 = 0;
    L13:
        if (r21 >= r10.length) goto L15;
        int r22 = zzbbs.zza(r10[r21]);
        int r23 = r22 & 255;
        int r24 = r22 >> 8;
        int r25 = r22 >> 16;
        r7[r21] = (byte) ((r22 >> 24) ^ ((r23 ^ (r24 & 255)) ^ (r25 & 255)));
        r21 = r21 + 1;
        goto L13
    }
}
