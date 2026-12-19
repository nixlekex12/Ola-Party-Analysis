package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class RG {
    public static boolean A00(View r2) {
        if (r2.getBackground() != null) goto L5;
    L8:
        return true;
    L5:
        if (Build.VERSION.SDK_INT >= 19) goto L7;
    L10:
        return false;
    L7:
        if (r2.getBackground().getAlpha() > 0) goto L10;
        goto L8
    }
}
