package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.39, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AnonymousClass39 {
    public static boolean A00(MotionEvent r0, int r1) {
        if ((r0.getSource() & r1) != r1) goto L6;
        return true;
    L6:
        return false;
    }
}
