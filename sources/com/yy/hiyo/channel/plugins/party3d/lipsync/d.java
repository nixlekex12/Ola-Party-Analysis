package com.yy.hiyo.channel.plugins.party3d.lipsync;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes7.dex */
class d {
    public static final byte[] a(float r3) {
        int r4 = Float.floatToIntBits(r3);
        return new byte[]{(byte) (r4 >> 24), (byte) (r4 >> 16), (byte) (r4 >> 8), (byte) r4};
    }

    public static float b(byte[] r2, int r3) {
        int r0 = ((r2[r3] << 24) | ((r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r2[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return Float.intBitsToFloat((r2[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0);
    }
}
