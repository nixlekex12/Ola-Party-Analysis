package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class PW implements View.OnTouchListener {
    public final /* synthetic */ C3638Sx A00;

    public PW(C3638Sx r1) {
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
        if (C3638Sx.A03(this.A00) >= browserFinalY) goto L10;
        C3638Sx.A0f(this.A00, false);
        return true;
    L10:
        return true;
    L9:
        C3638Sx.A05(this.A00, r4.getY());
        return true;
    }
}
