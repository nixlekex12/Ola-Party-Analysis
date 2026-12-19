package com.google.android.gms.internal.ads;

import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzasq {
    public static double zza(ByteBuffer r4) {
        byte[] r0 = new byte[4];
        r4.get(r0);
        int r5 = r0[0] << 24;
        int r1 = r0[1] << 16;
        int r2 = r0[2] << 8;
        int r6 = ((r5 & (-16777216)) | (r1 & 16711680)) | (65280 & r2);
        return ((double) (r6 | (r0[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) / 1.073741824E9d;
    }

    public static double zzb(ByteBuffer r4) {
        byte[] r0 = new byte[4];
        r4.get(r0);
        int r5 = r0[0] << 24;
        int r1 = r0[1] << 16;
        int r2 = r0[2] << 8;
        int r6 = ((r5 & (-16777216)) | (r1 & 16711680)) | (65280 & r2);
        return ((double) (r6 | (r0[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED))) / 65536.0d;
    }

    public static int zzc(byte r0) {
        if (r0 < 0) goto L4;
        return r0;
    L4:
        return r0 + PublisherCallbacks.NORMAL_FLOW;
    }

    public static int zzd(ByteBuffer r1) {
        int r0 = zzc(r1.get());
        int r2 = r0 << 8;
        return r2 + zzc(r1.get());
    }

    public static long zze(ByteBuffer r4) {
        long r0 = r4.getInt();
        if (r0 < 0) goto L5;
        return r0;
    L5:
        return r0 + 4294967296L;
    }

    public static long zzf(ByteBuffer r5) {
        long r0 = zze(r5) << 32;
        if (r0 < 0) goto L7;
        return r0 + zze(r5);
    L7:
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }
}
