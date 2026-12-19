package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgdx {
    public static char zza(long r4) {
        char r0 = (char) r4;
        if (r0 != r4) goto L5;
        boolean r1 = true;
    L6:
        zzfyg.zzg(r1, "Out of range: %s", r4);
        return r0;
    L5:
        r1 = false;
        goto L6
    }

    public static char zzb(byte r0, byte r1) {
        return (char) ((r0 << 8) | (r1 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }
}
