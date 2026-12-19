package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
final class zzaqc implements zzaqd {
    private final ByteBuffer zza;

    public zzaqc(ByteBuffer r1) {
        this.zza = r1.slice();
    }

    @Override // com.google.android.gms.internal.ads.zzaqd
    public final long zza() {
        return this.zza.capacity();
    }

    @Override // com.google.android.gms.internal.ads.zzaqd
    public final void zzb(MessageDigest[] r3, long r4, int r6) throws IOException {
        ByteBuffer r0 = this.zza;
        monitor-enter(r0);
        int r5 = (int) r4;     // Catch: Throwable -> L10
        this.zza.position(r5);     // Catch: Throwable -> L10
        this.zza.limit(r5 + r6);     // Catch: Throwable -> L10
        ByteBuffer r7 = this.zza.slice();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        int r8 = r3.length;
        int r1 = 0;
    L7:
        if (r1 >= r8) goto L9;
        MessageDigest r2 = r3[r1];
        r7.position(0);
        r2.update(r7);
        r1 = r1 + 1;
        goto L7
    L9:
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
