package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class JI implements View.OnTouchListener {
    public final /* synthetic */ VE A00;
    public final /* synthetic */ boolean A01;

    public JI(VE r1, boolean r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r2, MotionEvent r3) {
        if (this.A01 == false) goto L6;
        return false;
    L6:
        return true;
    }
}
