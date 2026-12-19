package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ND implements View.OnTouchListener {
    public ND() {
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        switch(r4.getAction()) {
            case 0: goto L6;
            case 1: goto L5;
            default: goto L4;
        };
    L4:
        return false;
    L5:
        AbstractC3447Lo.A0M(r3, 0);
        goto L4
    L6:
        AbstractC3447Lo.A0M(r3, NJ.A00());
        goto L4
    }
}
