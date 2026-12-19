package com.google.android.play.core.splitinstall.internal;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes3.dex */
final class zzc implements zzb {
    private final FileChannel zza;
    private final long zzb;
    private final long zzc;

    public zzc(FileChannel r1, long r2, long r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r4;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzb
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzb
    public final void zzb(MessageDigest[] r9, long r10, int r12) throws IOException {
        MappedByteBuffer r11 = this.zza.map(FileChannel.MapMode.READ_ONLY, this.zzb + r10, r12);
        r11.load();
        int r13 = 0;
    L4:
        if (r13 >= r9.length) goto L6;
        MessageDigest r0 = r9[r13];
        r11.position(0);
        r0.update(r11);
        r13 = r13 + 1;
        goto L4
    }
}
