package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3496Nl {
    public static void A00(View r2, boolean r3, View.OnClickListener r4) {
        if (r3 == true) goto L5;
        r2.setOnClickListener(r4);
        return;
    L5:
        if (r3 == false) goto L7;
        ViewOnClickListenerC3495Nk r1 = new ViewOnClickListenerC3495Nk(r4);
        r2.setOnClickListener(r1);
        r2.setOnTouchListener(new ViewOnTouchListenerC3494Nj(r1));
        return;
    }
}
