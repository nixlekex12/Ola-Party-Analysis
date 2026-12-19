package com.applovin.impl;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class rg {
    public static List a(byte[] r6) {
        long r0 = b(c(r6));
        long r2 = b(3840);
        ArrayList r4 = new ArrayList(3);
        r4.add(r6);
        r4.add(a(r0));
        r4.add(a(r2));
        return r4;
    }

    private static byte[] a(long r2) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(r2).array();
    }

    public static int b(byte[] r1) {
        return r1[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    private static long b(long r2) {
        return (r2 * 1000000000) / 48000;
    }

    private static int c(byte[] r2) {
        int r0 = (r2[11] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (r2[10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0;
    }
}
