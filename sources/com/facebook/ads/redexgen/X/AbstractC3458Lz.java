package com.facebook.ads.redexgen.X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3458Lz {
    public static final int A00 = 0;
    public static final ExecutorService A01 = null;
    public static volatile boolean A02;

    static {
        int r0 = Runtime.getRuntime().availableProcessors();
        A00 = r0;
        A01 = Executors.newFixedThreadPool(r0);
        A02 = true;
    }
}
