package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class ViewOnTouchListenerC3562Pz implements View.OnTouchListener {
    public final /* synthetic */ Q0 A00;

    public ViewOnTouchListenerC3562Pz(Q0 r1) {
        this.A00 = r1;
    }

    public /* synthetic */ ViewOnTouchListenerC3562Pz(Q0 r1, C9O r2) {
        this(r1);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r5, MotionEvent r6) {
        if (r6.getAction() != 1) goto L7;
        Q0.A01(this.A00, System.currentTimeMillis());
        Q0.A00(this.A00);
        Q0.A03(this.A00).A9u(Q0.A02(this.A00).A12(), new C3493Ni().A03(this.A00.getViewabilityChecker()).A02(this.A00.getTouchDataRecorder()).A05());
        return false;
    L7:
        return false;
    }
}
