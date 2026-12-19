package com.facebook.ads.redexgen.X;

import android.os.Trace;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class IC {
    public static void A00() {
        if (IF.A02 < 18) goto L6;
        A01();
        return;
    }

    public static void A01() {
        Trace.endSection();
    }

    public static void A02(String r2) {
        if (IF.A02 < 18) goto L6;
        A03(r2);
        return;
    }

    public static void A03(String r0) {
        Trace.beginSection(r0);
    }
}
