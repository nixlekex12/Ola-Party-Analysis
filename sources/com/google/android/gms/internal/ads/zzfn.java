package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfn {
    public static void zza(MediaFormat r1, String r2, int r3) {
        if (r3 == (-1)) goto L6;
        r1.setInteger(r2, r3);
        return;
    }

    public static void zzb(MediaFormat r3, List r4) {
        int r0 = 0;
    L4:
        if (r0 >= r4.size()) goto L6;
        r3.setByteBuffer("csd-" + r0, ByteBuffer.wrap((byte[]) r4.get(r0)));
        r0 = r0 + 1;
        goto L4
    }
}
