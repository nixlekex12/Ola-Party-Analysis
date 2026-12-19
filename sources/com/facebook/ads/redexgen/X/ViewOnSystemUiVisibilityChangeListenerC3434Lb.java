package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC3434Lb implements View.OnSystemUiVisibilityChangeListener {
    public int A00;
    public Window A01;
    public EnumC3433La A02;
    public final View A03;
    public final Runnable A04;

    public ViewOnSystemUiVisibilityChangeListenerC3434Lb(View r2) {
        this.A02 = EnumC3433La.A03;
        this.A04 = new C3670Ud(this);
        this.A03 = r2;
        r2.setOnSystemUiVisibilityChangeListener(this);
    }

    private void A00(int r4, boolean r5) {
        Window r0 = this.A01;
        if (r0 != null) goto L5;
        return;
    L5:
        WindowManager.LayoutParams r2 = r0.getAttributes();
        if (r5 == false) goto L10;
        r2.flags |= r4;
    L8:
        this.A01.setAttributes(r2);
        return;
    L10:
        r2.flags &= r4 ^ (-1);
        goto L8
    }

    public static /* synthetic */ void A01(ViewOnSystemUiVisibilityChangeListenerC3434Lb r0, boolean r1) {
        r0.A02(r1);
    }

    private void A02(boolean r6) {
        if (EnumC3433La.A03.equals(this.A02) == false) goto L5;
        return;
    L5:
        int r4 = 3840;
        if (r6 == true) goto L8;
        r4 = 3840 | 7;
    L8:
        Handler r3 = this.A03.getHandler();
        if (r3 == null) goto L12;
        if (r6 == false) goto L12;
        r3.removeCallbacks(this.A04);
        r3.postDelayed(this.A04, 2000);
    L12:
        this.A03.setSystemUiVisibility(r4);
    }

    public final void A03() {
        this.A01 = null;
    }

    public final void A04(Window r1) {
        this.A01 = r1;
    }

    public final void A05(EnumC3433La r5) {
        this.A02 = r5;
        switch(LZ.A00[this.A02.ordinal()]) {
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        A00(67108864, false);
        A00(134217728, false);
        this.A03.setSystemUiVisibility(0);
        return;
    L6:
        A00(67108864, true);
        A00(134217728, true);
        A02(false);
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int r2) {
        int diff = this.A00 ^ r2;
        this.A00 = r2;
        if ((diff & 2) == 0) goto L8;
        int diff2 = r2 & 2;
        if (diff2 != 0) goto L9;
        A02(true);
        return;
    L9:
        return;
    }
}
