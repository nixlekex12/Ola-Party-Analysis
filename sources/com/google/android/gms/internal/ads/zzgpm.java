package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgpm {
    public static final zzgze zza = null;

    static {
        zza = zzgze.zzb(new byte[0]);
    }

    public static final zzgze zza(int r2) {
        return zzgze.zzb(ByteBuffer.allocate(5).put((byte) 0).putInt(r2).array());
    }

    public static final zzgze zzb(int r2) {
        return zzgze.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(r2).array());
    }
}
