package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzbbx extends zzbbo {
    private MessageDigest zzb;
    private final int zzc;
    private final int zzd;

    public zzbbx(int r3) {
        int r1 = r3 >> 3;
        if ((r3 & 7) <= 0) goto L5;
        r1 = r1 + 1;
    L5:
        this.zzc = r1;
        this.zzd = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzbbo
    public final byte[] zzb(String r9) {
        Object r0 = this.zza;
        monitor-enter(r0);
        MessageDigest r1 = zza();     // Catch: Throwable -> L26
        this.zzb = r1;     // Catch: Throwable -> L26
        int r2 = 0;
        if (r1 != null) goto L9;
        byte[] r10 = new byte[0];     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        return r10;
    L9:
        r1.reset();     // Catch: Throwable -> L26
        this.zzb.update(r9.getBytes(Charset.forName("UTF-8")));     // Catch: Throwable -> L26
        byte[] r11 = this.zzb.digest();     // Catch: Throwable -> L26
        int r3 = r11.length;     // Catch: Throwable -> L26
        int r4 = this.zzc;     // Catch: Throwable -> L26
        if (r3 <= r4) goto L12;
        r3 = r4;
    L12:
        byte[] r5 = new byte[r3];     // Catch: Throwable -> L26
        System.arraycopy(r11, 0, r5, 0, r3);     // Catch: Throwable -> L26
        if ((this.zzd & 7) <= 0) goto L24;
        long r6 = 0;
    L16:
        if (r2 >= r3) goto L20;
        if (r2 <= 0) goto L19;
        r6 = r6 << 8;     // Catch: Throwable -> L26
    L19:
        r6 = r6 + ((long) (r5[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));     // Catch: Throwable -> L26
        r2 = r2 + 1;     // Catch: Throwable -> L26
        goto L16
    L20:
        long r7 = r6 >>> (8 - (this.zzd & 7));     // Catch: Throwable -> L26
        int r8 = this.zzc;     // Catch: Throwable -> L26
    L21:
        r8 = r8 - 1;     // Catch: Throwable -> L26
        if (r8 < 0) goto L24;
        r5[r8] = (byte) (255 & r7);     // Catch: Throwable -> L26
        r7 = r7 >>> 8;     // Catch: Throwable -> L26
    L24:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return r5;
    L26:
        th = move-exception;
        throw th;
    }
}
