package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class zzbew {
    public static boolean zza(@Nullable zzbfe r2, @Nullable zzbfb r3, String... r4) {
        if (r3 != null) goto L5;
        return false;
    L5:
        r2.zze(r3, com.google.android.gms.ads.internal.zzu.zzB().elapsedRealtime(), r4);
        return true;
    }
}
