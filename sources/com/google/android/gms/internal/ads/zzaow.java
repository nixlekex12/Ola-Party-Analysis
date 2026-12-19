package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
final class zzaow extends zzade {
    public zzaow(zzgb r17, long r18, long r20) {
        super(new zzacz(), new zzaov(r17, null), r18, 0, r18 + 1, 0, r20, 188, 1000);
    }

    static /* bridge */ /* synthetic */ int zzh(byte[] r3, int r4) {
        int r0 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r1 = r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return (r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (((r0 << 24) | (r1 << 16)) | (r2 << 8));
    }
}
