package com.facebook.ads.redexgen.X;

import android.widget.RelativeLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class KS extends RelativeLayout {
    public static final AtomicBoolean A00 = null;
    public static final AtomicReference<KJ> A01 = null;

    static {
        A00 = new AtomicBoolean();
        A01 = new AtomicReference();
    }

    public static void A00(boolean r1, KJ r2) {
        A00.set(r1);
        A01.set(r2);
    }
}
