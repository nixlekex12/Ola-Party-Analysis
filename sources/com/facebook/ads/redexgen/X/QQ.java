package com.facebook.ads.redexgen.X;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class QQ extends RelativeLayout implements QN {
    public SA A00;

    public QQ(C3780Yn r1) {
        super(r1);
    }

    public QQ(C3780Yn r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void A9R(SA r1) {
        this.A00 = r1;
        A07();
    }

    @Override // com.facebook.ads.redexgen.X.QN
    public final void AGl(SA r2) {
        A08();
        this.A00 = null;
    }

    public SA getVideoView() {
        return this.A00;
    }
}
