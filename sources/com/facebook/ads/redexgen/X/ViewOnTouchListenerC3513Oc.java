package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Oc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC3513Oc implements View.OnTouchListener {
    public final /* synthetic */ TT A00;

    public ViewOnTouchListenerC3513Oc(TT r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        int action = r4.getActionMasked();
        switch(action) {
            case 0: goto L9;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        return true;
    L6:
        float browserFinalY = r4.getY();
        if (TT.A00(this.A00) >= browserFinalY) goto L10;
        TT.A0c(this.A00, false);
        return true;
    L10:
        return true;
    L9:
        TT.A01(this.A00, r4.getY());
        return true;
    }
}
